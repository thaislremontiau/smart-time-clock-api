package api.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.TimeClockDTO;
import api.entities.Employee;
import api.entities.TimeClock;
import api.enums.TypeEnum;
import api.response.Responsee;
import api.services.EmployeeService;
import api.services.TimeClockService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/timeClock")
@CrossOrigin(origins = "*")
public class TimeClockController {

    private static final Logger log = LoggerFactory.getLogger(TimeClockController.class);
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    private final TimeClockService timeClockService;

    private final EmployeeService employeeService;

    @Value("${page.qt_per_page:10}")
    private int qtByPage;

    public TimeClockController(TimeClockService timeClockService, EmployeeService employeeService) {
        this.timeClockService = timeClockService;
        this.employeeService = employeeService;
    }

    /**
     * Return a list of time clocks for an employee.
     * 
     * @param employeeId
     * @return ResponseEntity<Response<TimeClockDTO>>
     */
    @GetMapping(value = "/employee/{employeeId}")
    public ResponseEntity<Responsee<Page<TimeClockDTO>>> listByEmployeeId(
            @PathVariable("employeeId") Long employeeId,
            @RequestParam(value = "pag", defaultValue = "0") int pag,
            @RequestParam(value = "ord", defaultValue = "id") String ord,
            @RequestParam(value = "dir", defaultValue = "DESC") String dir) {

        log.info("Fetching time clocks for employee ID: {}, page: {}",
                employeeId, pag);

        Responsee<Page<TimeClockDTO>> response = new Responsee<>();

        PageRequest pageRequest = PageRequest.of(
                pag, this.qtByPage, Direction.fromString(dir), ord);

        Page<TimeClock> timeClocks = this.timeClockService
                .findByEmployeeId(employeeId, pageRequest);

        Page<TimeClockDTO> timeClocksDto = timeClocks
                .map(this::convertTimeClockDto);

        response.setData(timeClocksDto);

        return ResponseEntity.ok(response);
    }

    /**
     * Return time clock by ID.
     * 
     * @param id
     * @return ResponseEntity<Response<TimeClockDTO>>
     */
    @GetMapping(value = "/{id}")
    public ResponseEntity<Responsee<TimeClockDTO>> listarPorId(@PathVariable("id") Long id) {
        log.info("Buscando lançamento por ID: {}", id);
        Responsee<TimeClockDTO> response = new Responsee<TimeClockDTO>();
        Optional<TimeClock> timeClock = this.timeClockService.findById(id);

        if (!timeClock.isPresent()) {
            log.info("Time Clock not found for ID: {}", id);
            response.getErrors().add("Time Clock not found for the id " + id);
            return ResponseEntity.badRequest().body(response);
        }

        response.setData(this.convertTimeClockDto(timeClock.get()));
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new time clock.
     * 
     * @param timeClockDto
     * @param result
     * @return ResponseEntity<Response<TimeClockDTO>>
     * @throws ParseException
     */
    @PostMapping
    public ResponseEntity<Responsee<TimeClockDTO>> create(@Valid @RequestBody TimeClockDTO timeClockDto,
            BindingResult result) throws ParseException {
        log.info("Adicionando lançamento: {}", timeClockDto.toString());
        Responsee<TimeClockDTO> response = new Responsee<TimeClockDTO>();
        verifyEmployee(timeClockDto, result);
        TimeClock timeClock = this.convertDtoToTimeClock(timeClockDto, result);

        if (result.hasErrors()) {
            log.error("Erro validando lançamento: {}", result.getAllErrors());
            result.getAllErrors().forEach(error -> response.getErrors().add(error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(response);
        }

        timeClock = this.timeClockService.persists(timeClock);
        response.setData(this.convertTimeClockDto(timeClock));
        return ResponseEntity.ok(response);
    }

    /**
     * Update time clock.
     * 
     * @param id
     * @param timeClockDto
     * @return ResponseEntity<Response<TimeClockDTO>>
     * @throws ParseException
     */
    @PutMapping(value = "/{id}")
    public ResponseEntity<Responsee<TimeClockDTO>> update(@PathVariable("id") Long id,
            @Valid @RequestBody TimeClockDTO timeClockDto, BindingResult result) throws ParseException {
        log.info("Atualizando lançamento: {}", timeClockDto.toString());
        Responsee<TimeClockDTO> response = new Responsee<TimeClockDTO>();
        verifyEmployee(timeClockDto, result);
        timeClockDto.setId(Optional.of(id));
        TimeClock timeClock = this.convertDtoToTimeClock(timeClockDto, result);

        if (result.hasErrors()) {
            log.error("Erro validando lançamento: {}", result.getAllErrors());
            result.getAllErrors().forEach(error -> response.getErrors().add(error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(response);
        }

        timeClock = this.timeClockService.persists(timeClock);
        response.setData(this.convertTimeClockDto(timeClock));
        return ResponseEntity.ok(response);
    }

    /**
     * Remove the time clock by ID.
     * 
     * @param id
     * @return ResponseEntity<Response<TimeClock>>
     */
    @DeleteMapping(value = "/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<Responsee<String>> delete(@PathVariable("id") Long id) {
        log.info("Deleting time clock: {}", id);
        Responsee<String> response = new Responsee<String>();
        Optional<TimeClock> lancamento = this.timeClockService.findById(id);

        if (!lancamento.isPresent()) {
            log.info("Error - Its not possible to remove due to the time clock ID: {} being invalid.", id);
            response.getErrors().add("Error while removing time clock. Record not found for the id " + id);
            return ResponseEntity.badRequest().body(response);
        }

        this.timeClockService.remove(id);
        return ResponseEntity.ok(new Responsee<String>());
    }

    /**
     * Verify employee existence and validity in the system.
     * 
     * @param timeClockDto
     * @param result
     */
    private void verifyEmployee(TimeClockDTO timeClockDto, BindingResult result) {
        if (timeClockDto.getEmployeeId() == null) {
            result.addError(new ObjectError("employee", "Employee not informed."));
            return;
        }

        log.info("Validando funcionário id {}: ", timeClockDto.getEmployeeId());
        Optional<Employee> funcionario = this.employeeService.findById(timeClockDto.getEmployeeId());
        if (!funcionario.isPresent()) {
            result.addError(new ObjectError("employee", "Employee not found. Invalid ID."));
        }
    }

    /**
     * Converte uma entidade lançamento para seu respectivo DTO.
     * 
     * @param lancamento
     * @return LancamentoDto
     */
    private TimeClockDTO convertTimeClockDto(TimeClock timeClock) {
        TimeClockDTO timeClockDto = new TimeClockDTO();
        timeClockDto.setId(Optional.of(timeClock.getId()));
        timeClockDto.setDate(this.dateFormat.format(timeClock.getDate()));
        timeClockDto.setType(timeClock.getType().toString());
        timeClockDto.setDescription(timeClock.getDescription());
        // timeClockDto.set(timeClock.getLocalizacao());
        timeClockDto.setEmployeeId(timeClock.getEmployee().getId());

        return timeClockDto;
    }

    /**
     * Convert the TimeClockDTO to one entity TimeClock.
     * 
     * @param timeClockDto
     * @param result
     * @return TimeClock
     * @throws ParseException
     */
    private TimeClock convertDtoToTimeClock(TimeClockDTO timeClockDto, BindingResult result)
            throws ParseException {
        TimeClock timeClock = new TimeClock();

        if (timeClockDto.getId().isPresent()) {
            Optional<TimeClock> tc = this.timeClockService.findById(timeClockDto.getId().get());
            if (tc.isPresent()) {
                timeClock = tc.get();
            } else {
                result.addError(new ObjectError("timeClock", "Time clock not found."));
            }
        } else {
            timeClock.setEmployee(new Employee());
            timeClock.getEmployee().setId(timeClockDto.getEmployeeId());
        }

        timeClock.setDescription(timeClockDto.getDescription());
        timeClock.setLocation(timeClockDto.getLocation());
        timeClock.setDate(Instant.parse(timeClockDto.getDate()));

        try {
            timeClock.setType(TypeEnum.valueOf(timeClockDto.getType()));
        } catch (IllegalArgumentException | NullPointerException e) {
            result.rejectValue("type", "invalid.type", "Invalid time clock type.");
        }

        return timeClock;
    }

}
