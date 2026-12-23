package com.smart_time_clock_api.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.security.NoSuchAlgorithmException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import api.SmartTimeClockApiApplication;
import api.entities.Employee;
import api.entities.Employer;
import api.enums.ProfileEnum;
import api.repositories.EmployeeRepository;
import api.repositories.EmployerRepository;
import api.utils.PasswordUtils;

@SpringBootTest(classes = SmartTimeClockApiApplication.class)
@ActiveProfiles("test")
@Transactional
public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository funcionarioRepository;

    @Autowired
    private EmployerRepository employerRepository;

    private static final String EMAIL = "email@email.com";
    private static final String EMPLOYEE_ID = "24291173474";

    @BeforeEach
    public void setUp() throws Exception {
        Employer employer = this.employerRepository.save(getEmployerDetails());
        this.funcionarioRepository.save(getEmployeeDetails(employer));
    }

    // @AfterEach
    // public final void tearDown() {
    // this.employerRepository.deleteAll();
    // }

    @Test
    public void testFindEmployeeByEmail() {
        Employee employee = this.funcionarioRepository.findByEmail(EMAIL);

        assertEquals(EMAIL, employee.getEmail());
    }

    @Test
    public void testFindEmployeeById() {
        Employee employee = this.funcionarioRepository.findByEmployeeId(EMPLOYEE_ID);

        assertEquals(EMPLOYEE_ID, employee.getEmployeeId());
    }

    @Test
    public void testFindEmployeeByEmailAndId() {
        Employee employee = this.funcionarioRepository.findByEmployeeIdOrEmail(EMPLOYEE_ID, EMAIL);

        assertNotNull(employee);
    }

    @Test
    public void testFindEmployeeByEmailOrIdForInvalidEmail() {
        Employee employee = this.funcionarioRepository.findByEmployeeIdOrEmail(EMPLOYEE_ID, "email@invalido.com");

        assertNotNull(employee);
    }

    @Test
    public void testFindEmployeeByEmailOrIdForInvalidId() {
        Employee employee = this.funcionarioRepository.findByEmployeeIdOrEmail("12345678901", EMAIL);

        assertNotNull(employee);
    }

    private Employee getEmployeeDetails(Employer employer) throws NoSuchAlgorithmException {
        Employee employee = new Employee();
        employee.setName("Harry");
        employee.setProfile(ProfileEnum.ROLE_USER);
        employee.setPassword(PasswordUtils.generateBCrypt("123456"));
        employee.setEmployeeId(EMPLOYEE_ID);
        employee.setEmail(EMAIL);
        employee.setEmployer(employer);
        return employee;
    }

    private Employer getEmployerDetails() {
        Employer employer = new Employer();
        employer.setCompanyName("Empresa de exemplo");
        employer.setAbn("51463645000100");
        return employer;
    }
}
