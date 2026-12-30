
package com.smart_time_clock_api.controllers;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import api.SmartTimeClockApiApplication;
import api.entities.Employer;
import api.services.EmployerService;

@SpringBootTest(classes = SmartTimeClockApiApplication.class)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
class EmployerControllerTest {

        @Autowired
        private MockMvc mvc;

        @MockitoBean
        private EmployerService employerService;

        private static final String FIND_EMPLOYER_BY_ABN_URL = "/api/employer/abn/";

        private static final Long ID = 1L;
        private static final String ABN = "51824753556";
        private static final String EMPLOYER_NAME = "Company XYZ";

        @Test
        void testFindEmployerByAbnNotFound() throws Exception {

                BDDMockito.given(
                                this.employerService.findByAbn(Mockito.anyString()))
                                .willReturn(Optional.empty());

                mvc.perform(MockMvcRequestBuilders
                                .get(FIND_EMPLOYER_BY_ABN_URL + ABN)
                                .accept(MediaType.APPLICATION_JSON))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.errors[0]")
                                                .value("Company not found for ABN " + ABN));
        }

        @Test
        void testFindEmployerByAbnSuccess() throws Exception {

                BDDMockito.given(
                                this.employerService.findByAbn(Mockito.anyString()))
                                .willReturn(Optional.of(this.createEmployer()));

                mvc.perform(MockMvcRequestBuilders
                                .get(FIND_EMPLOYER_BY_ABN_URL + ABN)
                                .accept(MediaType.APPLICATION_JSON))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.data.id").value(ID.intValue()))
                                .andExpect(jsonPath("$.data.employerName")
                                                .value(EMPLOYER_NAME))
                                .andExpect(jsonPath("$.data.abn").value(ABN))
                                .andExpect(jsonPath("$.errors").isEmpty());
        }

        private Employer createEmployer() {

                Employer employer = new Employer();

                employer.setId(ID);
                employer.setCompanyName(EMPLOYER_NAME);
                employer.setAbn(ABN);

                return employer;
        }
}
