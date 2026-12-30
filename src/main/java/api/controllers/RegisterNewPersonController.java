
package api.controllers;

import java.math.BigDecimal;
import java.security.NoSuchAlgorithmException;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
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

        public RegisterNewPersonController(
                        EmployerService employerService,
                        EmployeeService employeeService) {

                this.employerService = employerService;
                this.employeeService = employeeService;
        }

        /**
         * Registers a new employee under an existing employer.
         */
        @PostMapping
        @Transactional(rollbackFor = Exception.class)
        public ResponseEntity<Responsee<RegisterNewPersonDTO>> create(
                        @Valid @RequestBody RegisterNewPersonDTO registerNewPersonDTO,
                        BindingResult result) throws NoSuchAlgorithmException {

                log.info("Registering new employee.");

                // Validate DTO fields
                if (result.hasErrors()) {
                        return buildValidationErrorResponse(result);
                }

                // Find the existing employer
                Optional<Employer> employer = this.employerService
                                .findByAbn(registerNewPersonDTO.getAbn());

                if (employer.isEmpty()) {
                        result.rejectValue(
                                        "abn",
                                        "employer.notFound",
                                        "Company not registered.");
                }

                // Check for existing employee records
                this.validateExistingDetails(registerNewPersonDTO, result);

                if (result.hasErrors()) {
                        return buildValidationErrorResponse(result);
                }

                // Convert DTO to employee entity
                Employee employee = this.convertDtoToEmployee(registerNewPersonDTO, result);

                if (result.hasErrors()) {
                        return buildValidationErrorResponse(result);
                }

                // Associate employee with employer
                employee.setEmployer(employer.orElseThrow());

                // Persist employee
                this.employeeService.persists(employee);

                // Build response
                Responsee<RegisterNewPersonDTO> response = new Responsee<>();

                response.setData(this.convertRegisterNewPersonDto(employee));

                log.info("Employee registration completed.");

                return ResponseEntity.ok(response);
        }

        /**
         * Builds a response containing validation errors.
         */
        private ResponseEntity<Responsee<RegisterNewPersonDTO>> buildValidationErrorResponse(BindingResult result) {

                Responsee<RegisterNewPersonDTO> response = new Responsee<>();

                result.getAllErrors().forEach(error -> response.getErrors().add(error.getDefaultMessage()));

                log.warn("Employee registration rejected. Validation errors: {}",
                                result.getErrorCount());

                return ResponseEntity.badRequest().body(response);
        }

        /**
         * Checks whether the employee already exists.
         */
        private void validateExistingDetails(
                        RegisterNewPersonDTO registerNewPersonDTO,
                        BindingResult result) {

                this.employeeService
                                .findByEmployeeId(registerNewPersonDTO.getPersonId())
                                .ifPresent(employee -> result.rejectValue(
                                                "personId",
                                                "personId.duplicate",
                                                "Identification already exists."));

                this.employeeService
                                .findByEmail(registerNewPersonDTO.getEmail())
                                .ifPresent(employee -> result.rejectValue(
                                                "email",
                                                "email.duplicate",
                                                "Email already exists."));
        }

        /**
         * Converts registration DTO data into an employee entity.
         */
        private Employee convertDtoToEmployee(
                        RegisterNewPersonDTO registerNewPersonDTO,
                        BindingResult result) throws NoSuchAlgorithmException {

                Employee employee = new Employee();

                employee.setName(registerNewPersonDTO.getName());
                employee.setEmail(registerNewPersonDTO.getEmail());
                employee.setEmployeeId(registerNewPersonDTO.getPersonId());
                employee.setProfile(ProfileEnum.ROLE_USER);

                // Validate and convert lunch hours
                registerNewPersonDTO.getLunchHours().ifPresent(value -> {
                        try {
                                float hours = Float.parseFloat(value);

                                if (!Float.isFinite(hours) || hours < 0 || hours > 24) {
                                        throw new NumberFormatException();
                                }

                                employee.setHoursLunch(hours);

                        } catch (NumberFormatException e) {
                                result.rejectValue(
                                                "lunchHours",
                                                "lunchHours.invalid",
                                                "Lunch hours must be between 0 and 24.");
                        }
                });

                // Validate and convert daily work hours
                registerNewPersonDTO.getDailyWorkHours().ifPresent(value -> {
                        try {
                                float hours = Float.parseFloat(value);

                                if (!Float.isFinite(hours) || hours <= 0 || hours > 24) {
                                        throw new NumberFormatException();
                                }

                                employee.setHoursWorked(hours);

                        } catch (NumberFormatException e) {
                                result.rejectValue(
                                                "dailyWorkHours",
                                                "dailyWorkHours.invalid",
                                                "Daily work hours must be greater than 0 and no more than 24.");
                        }
                });

                // Validate and convert hourly rate
                registerNewPersonDTO.getHourlyRate().ifPresent(value -> {
                        try {
                                BigDecimal hourlyRate = new BigDecimal(value);

                                if (hourlyRate.signum() < 0) {
                                        throw new NumberFormatException();
                                }

                                employee.setHourlyRate(hourlyRate);

                        } catch (NumberFormatException e) {
                                result.rejectValue(
                                                "hourlyRate",
                                                "hourlyRate.invalid",
                                                "Hourly rate must be a valid non-negative number.");
                        }
                });

                // Encrypt password only after successful validation
                if (!result.hasErrors()) {
                        employee.setPassword(
                                        PasswordUtils.generateBCrypt(
                                                        registerNewPersonDTO.getPassword()));
                }

                return employee;
        }

        /**
         * Converts employee data into a response DTO.
         */
        private RegisterNewPersonDTO convertRegisterNewPersonDto(
                        Employee employee) {

                RegisterNewPersonDTO registerNewPersonDTO = new RegisterNewPersonDTO();

                registerNewPersonDTO.setId(employee.getId());
                registerNewPersonDTO.setName(employee.getName());
                registerNewPersonDTO.setEmail(employee.getEmail());
                registerNewPersonDTO.setPersonId(employee.getEmployeeId());

                registerNewPersonDTO.setAbn(
                                employee.getEmployer().getAbn());

                employee.getHoursLunchOpt().ifPresent(hoursLunch -> registerNewPersonDTO.setLunchHours(
                                Optional.of(Float.toString(hoursLunch))));

                employee.getHoursWorkedOpt().ifPresent(hoursWorked -> registerNewPersonDTO.setDailyWorkHours(
                                Optional.of(Float.toString(hoursWorked))));

                employee.getHourlyRateOpt().ifPresent(hourlyRate -> registerNewPersonDTO.setHourlyRate(
                                Optional.of(hourlyRate.toPlainString())));

                return registerNewPersonDTO;
        }
}
