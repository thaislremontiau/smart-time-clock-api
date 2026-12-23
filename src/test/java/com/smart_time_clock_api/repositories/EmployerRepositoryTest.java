package com.smart_time_clock_api.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import api.SmartTimeClockApiApplication;
import api.entities.Employer;
import api.repositories.EmployerRepository;

@SpringBootTest(classes = SmartTimeClockApiApplication.class)
@ActiveProfiles("test")
@Transactional
public class EmployerRepositoryTest {

    @Autowired
    private EmployerRepository employerRepository;

    private static final String abn = "51463645000100";

    @BeforeEach
    public void setUp() throws Exception {
        Employer employer = new Employer();
        employer.setCompanyName("Empresa de exemplo");
        employer.setAbn(abn);
        this.employerRepository.save(employer);
    }

    // @AfterEach
    // public final void tearDown() {
    // this.employerRepository.deleteAll();
    // }

    @Test
    public void testFindByAbn() {
        Employer employer = this.employerRepository.findByAbn(abn);

        assertNotNull(employer);
        assertEquals(abn, employer.getAbn());
    }

}
