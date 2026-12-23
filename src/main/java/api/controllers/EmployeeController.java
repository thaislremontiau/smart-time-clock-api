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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.EmployeeDTO;
import api.entities.Employee;
import api.response.Responsee;
import api.services.EmployeeService;
import api.utils.PasswordUtils;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employee")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * Updates the employee's data based on the information found in the DTO.
     * 
     * @param id
     * @param employeeDto
     * @param result
     * @return ResponseEntity<Response<EmployeeDTO>>
     * @throws NoSuchAlgorithmException
     */
    @PutMapping(value = "/{id}")
    public ResponseEntity<Responsee<EmployeeDTO>> atualizar(@PathVariable("id") Long id,
            @Valid @RequestBody EmployeeDTO employeeDTO, BindingResult result) throws NoSuchAlgorithmException {
        log.info("Updating Employee: {}", employeeDTO.toString());
        Responsee<EmployeeDTO> response = new Responsee<EmployeeDTO>();

        Optional<Employee> employee = this.employeeService.findById(id);
        if (!employee.isPresent()) {
            result.addError(new ObjectError("employee", "Employee not found."));
        }

        this.updateEmployeeDetails(employee.get(), employeeDTO, result);

        if (result.hasErrors()) {
            log.error("Error validating employee: {}", result.getAllErrors());
            result.getAllErrors().forEach(error -> response.getErrors().add(error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(response);
        }

        this.employeeService.persists(employee.get());
        response.setData(this.converterEmployeeDto(employee.get()));

        return ResponseEntity.ok(response);
    }

    /**
     * Updates the employee's data based on the information found in the DTO.
     * 
     * @param employee
     * @param employeeDto
     * @param result
     * @throws NoSuchAlgorithmException
     */
    private void updateEmployeeDetails(Employee employee, EmployeeDTO employeeDto, BindingResult result)
            throws NoSuchAlgorithmException {
        employee.setName(employeeDto.getName());

        if (!employee.getEmail().equals(employeeDto.getEmail())) {
            this.employeeService.findByEmail(employeeDto.getEmail())
                    .ifPresent(func -> result.addError(new ObjectError("email", "Email already exists.")));
            employee.setEmail(employeeDto.getEmail());
        }

        employee.setHoursLunch(null);
        employeeDto.getLunchHours()
                .ifPresent(hoursLunch -> employee.setHoursLunch(Float.valueOf(hoursLunch)));

        employee.setHoursWorked(null);
        employeeDto.getDailyWorkHours()
                .ifPresent(hoursWorked -> employee.setHoursWorked(Float.valueOf(hoursWorked)));

        employee.setHourlyRate(null);
        employeeDto.getHourlyRate()
                .ifPresent(hourlyRate -> employee.setHourlyRate(new BigDecimal(hourlyRate)));

        if (employeeDto.getPassword().isPresent()) {
            employee.setPassword(PasswordUtils.generateBCrypt(employeeDto.getPassword().get()));
        }
    }

    /**
     * Return the DTO with the employee's data.
     * 
     * @param employee
     * @return EmployeeDTO
     */
    private EmployeeDTO converterEmployeeDto(Employee employee) {
        EmployeeDTO employeeDto = new EmployeeDTO();
        employeeDto.setId(employee.getId());
        employeeDto.setEmail(employee.getEmail());
        employeeDto.setName(employee.getName());
        employee.getHoursLunchOpt().ifPresent(
                hoursLunch -> employeeDto.setLunchHours(Optional.of(Float.toString(hoursLunch))));
        employee.getHoursWorkedOpt().ifPresent(
                hoursWorked -> employeeDto.setDailyWorkHours(Optional.of(Float.toString(hoursWorked))));
        employee.getHourlyRateOpt()
                .ifPresent(hourlyRate -> employeeDto.setHourlyRate(Optional.of(hourlyRate.toString())));

        return employeeDto;
    }
}
