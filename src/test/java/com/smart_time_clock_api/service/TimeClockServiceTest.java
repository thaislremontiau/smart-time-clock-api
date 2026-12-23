package com.smart_time_clock_api.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.transaction.annotation.Transactional;

import api.SmartTimeClockApiApplication;
import api.entities.TimeClock;
import api.repositories.TimeClockRepository;
import api.services.TimeClockService;

@SpringBootTest(classes = SmartTimeClockApiApplication.class)
@ActiveProfiles("test")
@Transactional
public class TimeClockServiceTest {

    @MockitoBean
    private TimeClockRepository timeClockRepository;

    @Autowired
    private TimeClockService timeClockService;

    @BeforeEach
    public void setUp() throws Exception {
        BDDMockito
                .given(this.timeClockRepository.findByEmployeeId(Mockito.anyLong(), Mockito.any(PageRequest.class)))
                .willReturn(new PageImpl<TimeClock>(new ArrayList<TimeClock>()));
        BDDMockito.given(this.timeClockRepository.findById(Mockito.anyLong())).willReturn(Optional.of(new TimeClock()));
        BDDMockito.given(this.timeClockRepository.save(Mockito.any(TimeClock.class))).willReturn(new TimeClock());
    }

    @Test
    public void testFindTimeClockByEmployeeId() {
        Page<TimeClock> timeClock = this.timeClockService
                .findByEmployeeId(1L, PageRequest.of(0, 10));

        assertNotNull(timeClock);
    }

    @Test
    public void testFindTimeClockById() {
        Optional<TimeClock> timeClock = this.timeClockService.findById(1L);

        assertTrue(timeClock.isPresent());
    }

    @Test
    public void testPersistsTimeClock() {
        TimeClock timeClock = this.timeClockService.persists(new TimeClock());

        assertNotNull(timeClock);
    }
}
