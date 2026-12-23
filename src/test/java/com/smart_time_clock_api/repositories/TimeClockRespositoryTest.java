package com.smart_time_clock_api.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import api.SmartTimeClockApiApplication;
import api.entities.Employee;
import api.entities.Employer;
import api.entities.TimeClock;
import api.enums.ProfileEnum;
import api.enums.TypeEnum;
import api.repositories.EmployeeRepository;
import api.repositories.EmployerRepository;
import api.repositories.TimeClockRepository;
import api.utils.PasswordUtils;

@SpringBootTest(classes = SmartTimeClockApiApplication.class)
@ActiveProfiles("test")
@Transactional
public class TimeClockRespositoryTest {

    @Autowired
    private TimeClockRepository timeClockRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployerRepository employerRepository;

    private Long employeeId;

    @BeforeEach
    public void setUp() throws Exception {
        Employer employer = this.employerRepository.save(obterDadosEmployer());

        Employee employee = this.employeeRepository.save(obterDadosEmployee(employer));
        this.employeeId = employee.getId();

        this.timeClockRepository.save(obterDadosTimeClock(employee));
        this.timeClockRepository.save(obterDadosTimeClock(employee));
    }

    // @AfterEach
    // public void tearDown() throws Exception {
    // this.timeClockRepository.deleteAll();
    // }

    @Test
    public void testBuscarLancamentosPorFuncionarioId() {
        List<TimeClock> lancamentos = this.timeClockRepository.findByEmployeeId(employeeId);

        assertEquals(2, lancamentos.size());
    }

    @Test
    public void testBuscarLancamentosPorFuncionarioIdPaginado() {
        PageRequest page = PageRequest.of(0, 10);
        Page<TimeClock> lancamentos = this.timeClockRepository.findByEmployeeId(employeeId, page);

        assertEquals(2, lancamentos.getTotalElements());
    }

    private TimeClock obterDadosTimeClock(Employee employee) {
        TimeClock timeClock = new TimeClock();
        timeClock.setDate(Instant.now());
        timeClock.setType(TypeEnum.LUNCH_START);
        timeClock.setEmployee(employee);
        return timeClock;
    }

    private Employee obterDadosEmployee(Employer employer) throws NoSuchAlgorithmException {
        Employee employee = new Employee();
        employee.setName("Fulano de Tal");
        employee.setProfile(ProfileEnum.ROLE_USER);
        employee.setPassword(PasswordUtils.generateBCrypt("123456"));
        employee.setEmployeeId("24291173474");
        employee.setEmail("email@email.com");
        employee.setEmployer(employer);
        return employee;
    }

    private Employer obterDadosEmployer() {
        Employer employer = new Employer();
        employer.setCompanyName("Empresa de exemplo");
        employer.setAbn("51463645000100");
        return employer;
    }
}
