package api.controllers;

import java.security.NoSuchAlgorithmException;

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

    public RegisterNewAbnController(EmployeeService employeeService, EmployerService employerService) {
        this.employeeService = employeeService;
        this.employerService = employerService;
    }

    /**
     * Register a new legal entity in the system ABN.
     * 
     * @param RegisterNewAbnDTO
     * @param result
     * @return ResponseEntity<Response<RegisterNewAbnDTO>>
     * @throws NoSuchAlgorithmException
     */
    @PostMapping
    public ResponseEntity<Responsee<RegisterNewAbnDTO>> cadastrar(
            @Valid @RequestBody RegisterNewAbnDTO registerNewAbnDTO,
            BindingResult result) throws NoSuchAlgorithmException {
        log.info("Registering PJ: {}", registerNewAbnDTO.toString());
        Responsee<RegisterNewAbnDTO> response = new Responsee<RegisterNewAbnDTO>();

        validadeExistsDetails(registerNewAbnDTO, result);
        Employer employer = this.convertDtoToCompanyEmployer(registerNewAbnDTO);
        Employee employee = this.convertDtoToEmployee(registerNewAbnDTO, result);

        if (result.hasErrors()) {
            log.error("Error validating ABN registration data: {}", result.getAllErrors());
            result.getAllErrors().forEach(error -> response.getErrors().add(error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(response);
        }

        this.employerService.persists(employer);
        employee.setEmployer(employer);
        this.employeeService.persists(employee);

        response.setData(this.convertRegisterNewAbnDTO(employee));
        return ResponseEntity.ok(response);
    }

    /**
     * Verify if the company or employee already exist in the database.
     * 
     * @param registerNewAbnDTO
     * @param result
     */
    private void validadeExistsDetails(RegisterNewAbnDTO registerNewAbnDTO, BindingResult result) {
        this.employerService.findByAbn(registerNewAbnDTO.getAbn())
                .ifPresent(employer -> result.addError(new ObjectError("employer", "ABN já existente.")));

        this.employeeService.findByEmployeeId(registerNewAbnDTO.getPersonId())
                .ifPresent(employee -> result.addError(new ObjectError("employee", "Identification already exists.")));

        this.employeeService.findByEmail(registerNewAbnDTO.getEmail())
                .ifPresent(employee -> result.addError(new ObjectError("employee", "Email already exists.")));
    }

    /**
     * Converte os dados do DTO para empresa.
     * 
     * @param registerNewAbnDTO
     * @return employer
     */
    private Employer convertDtoToCompanyEmployer(RegisterNewAbnDTO registerNewAbnDTO) {
        Employer employer = new Employer();
        employer.setAbn(registerNewAbnDTO.getAbn());
        employer.setCompanyName(registerNewAbnDTO.getCompanyName());

        return employer;
    }

    /**
     * Convert dto data to employee.
     * 
     * @param registerNewAbnDTO
     * @param result
     * @return Employee
     * @throws NoSuchAlgorithmException
     */
    private Employee convertDtoToEmployee(RegisterNewAbnDTO registerNewAbnDTO, BindingResult result)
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
     * Add to DTO employee and employer details.
     * 
     * @param employee
     * @return RegisterNewAbnDTO
     */
    private RegisterNewAbnDTO convertRegisterNewAbnDTO(Employee employee) {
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
