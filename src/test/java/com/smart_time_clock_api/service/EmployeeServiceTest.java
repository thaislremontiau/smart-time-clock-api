package com.smart_time_clock_api.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.transaction.annotation.Transactional;

import api.SmartTimeClockApiApplication;
import api.entities.Employee;
import api.repositories.EmployeeRepository;
import api.services.EmployeeService;

@SpringBootTest(classes = SmartTimeClockApiApplication.class)
@ActiveProfiles("test")
@Transactional
public class EmployeeServiceTest {

    @MockitoBean
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeService employeeService;

    @BeforeEach
    public void setUp() throws Exception {
        BDDMockito.given(this.employeeRepository.save(Mockito.any(Employee.class))).willReturn(new Employee());
        BDDMockito.given(this.employeeRepository.findById(Mockito.anyLong())).willReturn(Optional.of(new Employee()));
        BDDMockito.given(this.employeeRepository.findByEmail(Mockito.anyString())).willReturn(new Employee());
        BDDMockito.given(this.employeeRepository.findByEmployeeId(Mockito.anyString())).willReturn(new Employee());
    }

    @Test
    public void testPersistsEmployee() {
        Employee employee = this.employeeService.persists(new Employee());

        assertNotNull(employee);
    }

    @Test
    public void testFindById() {
        Optional<Employee> employee = this.employeeService.findById(1L);

        assertTrue(employee.isPresent());
    }

    @Test
    public void testFindByEmail() {
        Optional<Employee> employee = this.employeeService.findByEmail("email@email.com");

        assertTrue(employee.isPresent());
    }

    @Test
    public void testFindByEmployeeId() {
        Optional<Employee> employee = this.employeeService.findByEmployeeId("EMP001");

        assertTrue(employee.isPresent());
    }
}
