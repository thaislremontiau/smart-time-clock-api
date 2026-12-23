package com.smart_time_clock_api.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.smart_time_clock_api.entities.Employer;

import api.repositories.EmployerRepository;

@SpringBootTest
@ActiveProfiles("test")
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

    @AfterEach
    public final void tearDown() {
        this.employerRepository.deleteAll();
    }

    @Test
    public void testFindByAbn() {
        Employer employer = this.employerRepository.findByAbn(abn);

        assertNotNull(employer);
        assertEquals(abn, employer.getAbn());
    }

}
