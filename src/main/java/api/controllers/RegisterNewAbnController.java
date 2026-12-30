
package api.controllers;

import java.security.NoSuchAlgorithmException;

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

import api.dtos.RegisterNewAbnDTO;
import api.entities.Employee;
import api.entities.Employer;
import api.enums.ProfileEnum;
import api.response.Responsee;
import api.services.EmployeeService;
import api.services.EmployerService;
import api.utils.PasswordUtils;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/register-new-abn")
@CrossOrigin(origins = "*")
public class RegisterNewAbnController {

    private static final Logger log = LoggerFactory.getLogger(RegisterNewAbnController.class);

    private final EmployeeService employeeService;
    private final EmployerService employerService;

    public RegisterNewAbnController(
            EmployeeService employeeService,
            EmployerService employerService) {

        this.employeeService = employeeService;
        this.employerService = employerService;
    }

    /**
     * Registers a new company and its administrator.
     */
    @PostMapping
    @Transactional(rollbackFor = Exception.class)
    public ResponseEntity<Responsee<RegisterNewAbnDTO>> create(
            @Valid @RequestBody RegisterNewAbnDTO registerNewAbnDTO,
            BindingResult result) throws NoSuchAlgorithmException {

        log.info("Registering new employer and administrator.");

        // Validate DTO fields
        if (result.hasErrors()) {
            return buildValidationErrorResponse(result);
        }

        // Check for existing records
        this.validateExistingDetails(registerNewAbnDTO, result);

        if (result.hasErrors()) {
            return buildValidationErrorResponse(result);
        }

        // Convert DTO to entities
        Employer employer = this.convertDtoToCompanyEmployer(registerNewAbnDTO);

        Employee employee = this.convertDtoToEmployee(registerNewAbnDTO);

        // Persist employer and employee
        this.employerService.persists(employer);

        employee.setEmployer(employer);

        this.employeeService.persists(employee);

        // Build response
        Responsee<RegisterNewAbnDTO> response = new Responsee<>();

        response.setData(this.convertRegisterNewAbnDTO(employee));

        log.info("Employer and administrator registered successfully.");

        return ResponseEntity.ok(response);
    }

    /**
     * Builds a response containing validation errors.
     */
    private ResponseEntity<Responsee<RegisterNewAbnDTO>> buildValidationErrorResponse(BindingResult result) {

        Responsee<RegisterNewAbnDTO> response = new Responsee<>();

        result.getAllErrors().forEach(error -> response.getErrors().add(error.getDefaultMessage()));

        log.warn("Registration rejected. Validation errors: {}", result.getErrorCount());

        return ResponseEntity.badRequest().body(response);
    }

    /**
     * Checks whether the company or employee already exists.
     */
    private void validateExistingDetails(
            RegisterNewAbnDTO registerNewAbnDTO,
            BindingResult result) {

        this.employerService.findByAbn(registerNewAbnDTO.getAbn())
                .ifPresent(employer -> result.rejectValue(
                        "abn",
                        "abn.duplicate",
                        "ABN already exists."));

        this.employeeService
                .findByEmployeeId(registerNewAbnDTO.getPersonId())
                .ifPresent(employee -> result.rejectValue(
                        "personId",
                        "personId.duplicate",
                        "Identification already exists."));

        this.employeeService.findByEmail(registerNewAbnDTO.getEmail())
                .ifPresent(employee -> result.rejectValue(
                        "email",
                        "email.duplicate",
                        "Email already exists."));
    }

    /**
     * Converts registration DTO data into an employer entity.
     */
    private Employer convertDtoToCompanyEmployer(RegisterNewAbnDTO registerNewAbnDTO) {

        Employer employer = new Employer();
        employer.setAbn(registerNewAbnDTO.getAbn());
        employer.setCompanyName(registerNewAbnDTO.getCompanyName());

        return employer;
    }

    /**
     * Converts registration DTO data into an employee entity.
     */
    private Employee convertDtoToEmployee(
            RegisterNewAbnDTO registerNewAbnDTO)
            throws NoSuchAlgorithmException {

        Employee employee = new Employee();
        employee.setName(registerNewAbnDTO.getName());
        employee.setEmail(registerNewAbnDTO.getEmail());
        employee.setEmployeeId(registerNewAbnDTO.getPersonId());
        employee.setProfile(ProfileEnum.ROLE_ADMIN);
        employee.setPassword(PasswordUtils.generateBCrypt(registerNewAbnDTO.getPassword()));

        return employee;
    }

    /**
     * Converts employee and employer data into a response DTO.
     */
    private RegisterNewAbnDTO convertRegisterNewAbnDTO(
            Employee employee) {

        RegisterNewAbnDTO registerNewAbnDTO = new RegisterNewAbnDTO();
        registerNewAbnDTO.setId(employee.getId());
        registerNewAbnDTO.setName(employee.getName());
        registerNewAbnDTO.setEmail(employee.getEmail());
        registerNewAbnDTO.setPersonId(employee.getEmployeeId());

        registerNewAbnDTO.setCompanyName(employee.getEmployer().getCompanyName());

        registerNewAbnDTO.setAbn(employee.getEmployer().getAbn());

        return registerNewAbnDTO;
    }
}
