package api.controllers;

import java.math.BigDecimal;
import java.security.NoSuchAlgorithmException;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.RegisterNewPersonDTO;
import api.entities.Employee;
import api.entities.Employer;
import api.enums.ProfileEnum;
import api.response.Responsee;
import api.services.EmployeeService;
import api.services.EmployerService;
import api.utils.PasswordUtils;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/register-new-person")
@CrossOrigin(origins = "*")
public class RegisterNewPersonController {

    private static final Logger log = LoggerFactory.getLogger(RegisterNewPersonController.class);

    private final EmployerService employerService;

    private final EmployeeService employeeService;

    public RegisterNewPersonController(EmployerService employerService, EmployeeService employeeService) {
        this.employerService = employerService;
        this.employeeService = employeeService;
    }

    /**
     * Register the employee as a physical person in the system.
     * 
     * @param RegisterNewPersonDTO
     * @param result
     * @return ResponseEntity<Response<RegisterNewPersonDTO>>
     * @throws NoSuchAlgorithmException
     */
    @PostMapping
    public ResponseEntity<Responsee<RegisterNewPersonDTO>> cadastrar(
            @Valid @RequestBody RegisterNewPersonDTO registerNewPersonDTO,
            BindingResult result) throws NoSuchAlgorithmException {
        log.info("Cadastrando PF: {}", registerNewPersonDTO.toString());
        Responsee<RegisterNewPersonDTO> response = new Responsee<RegisterNewPersonDTO>();

        validarDadosExistentes(registerNewPersonDTO, result);
        Employee employee = this.convertDtoToEmployee(registerNewPersonDTO, result);

        if (result.hasErrors()) {
            log.error("Erro validando dados de cadastro PF: {}", result.getAllErrors());
            result.getAllErrors().forEach(error -> response.getErrors().add(error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(response);
        }

        Optional<Employer> employer = this.employerService.findByAbn(registerNewPersonDTO.getAbn());
        employer.ifPresent(emp -> employee.setEmployer(emp));
        this.employeeService.persists(employee);

        response.setData(this.convertRegisterNewPersonDto(employee));
        return ResponseEntity.ok(response);
    }

    /**
     * Verify if the company is registered and if the employee does not exist in the
     * database.
     * 
     * @param registerNewPersonDTO
     * @param result
     */
    private void validarDadosExistentes(RegisterNewPersonDTO registerNewPersonDTO, BindingResult result) {
        Optional<Employer> employer = this.employerService.findByAbn(registerNewPersonDTO.getAbn());
        if (!employer.isPresent()) {
            result.addError(new ObjectError("employer", "Company not registered."));
        }

        this.employeeService.findByEmployeeId(registerNewPersonDTO.getPersonId())
                .ifPresent(func -> result.addError(new ObjectError("employee", "Identification already exists.")));

        this.employeeService.findByEmail(registerNewPersonDTO.getEmail())
                .ifPresent(func -> result.addError(new ObjectError("employee", "Email already exists.")));
    }

    /**
     * Converte os dados do DTO para funcionário.
     * 
     * @param cadastroPFDto
     * @param result
     * @return employee
     * @throws NoSuchAlgorithmException
     */
    private Employee convertDtoToEmployee(RegisterNewPersonDTO registerNewPersonDTO, BindingResult result)
            throws NoSuchAlgorithmException {
        Employee employee = new Employee();
        employee.setName(registerNewPersonDTO.getName());
        employee.setEmail(registerNewPersonDTO.getEmail());
        employee.setEmployeeId(registerNewPersonDTO.getPersonId());
        employee.setProfile(ProfileEnum.ROLE_USER);
        employee.setPassword(PasswordUtils.generateBCrypt(registerNewPersonDTO.getPassword()));
        registerNewPersonDTO.getLunchHours()
                .ifPresent(lunchHours -> employee.setHoursLunch(Float.valueOf(lunchHours)));
        registerNewPersonDTO.getDailyWorkHours()
                .ifPresent(dailyWorkHours -> employee.setHoursWorked(Float.valueOf(dailyWorkHours)));
        registerNewPersonDTO.getHourlyRate()
                .ifPresent(hourlyRate -> employee.setHourlyRate(new BigDecimal(hourlyRate)));

        return employee;
    }

    /**
     * Popula o DTO de cadastro com os dados do funcionário e empresa.
     * 
     * @param employee
     * @return RegisterNewPersonDTO
     */
    private RegisterNewPersonDTO convertRegisterNewPersonDto(Employee employee) {
        RegisterNewPersonDTO registerNewPersonDTO = new RegisterNewPersonDTO();
        registerNewPersonDTO.setId(employee.getId());
        registerNewPersonDTO.setName(employee.getName());
        registerNewPersonDTO.setEmail(employee.getEmail());
        registerNewPersonDTO.setPersonId(employee.getEmployeeId());
        registerNewPersonDTO.setAbn(employee.getEmployer().getAbn());
        employee.getHoursLunchOpt().ifPresent(hoursLunch -> registerNewPersonDTO
                .setLunchHours(Optional.of(Float.toString(hoursLunch))));
        employee.getHoursWorkedOpt().ifPresent(
                hoursWorked -> registerNewPersonDTO
                        .setDailyWorkHours(Optional.of(Float.toString(hoursWorked))));
        employee.getHourlyRateOpt()
                .ifPresent(hourlyRate -> registerNewPersonDTO.setHourlyRate(Optional.of(hourlyRate.toString())));

        return registerNewPersonDTO;
    }

}
