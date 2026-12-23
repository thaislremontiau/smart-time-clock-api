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
import api.entities.Employer;
import api.repositories.EmployerRepository;
import api.services.EmployerService;

@SpringBootTest(classes = SmartTimeClockApiApplication.class)
@ActiveProfiles("test")
@Transactional
public class EmployerServiceTest {

    @MockitoBean
    private EmployerRepository employerRepository;

    @Autowired
    private EmployerService employerService;

    private static final String abn = "51463645000100";

    @BeforeEach
    public void setUp() throws Exception {
        BDDMockito.given(this.employerRepository.findByAbn(Mockito.anyString())).willReturn(new Employer());
        BDDMockito.given(this.employerRepository.save(Mockito.any(Employer.class))).willReturn(new Employer());
    }

    @Test
    public void testFindByAbn() {
        Optional<Employer> employer = this.employerService.findByAbn(abn);

        assertTrue(employer.isPresent());
    }

    @Test
    public void testPersistsEmployer() {
        Employer employer = this.employerService.persists(new Employer());

        assertNotNull(employer);
    }
}
