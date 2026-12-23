package com.smart_time_clock_api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import api.SmartTimeClockApiApplication;

@SpringBootTest(classes = SmartTimeClockApiApplication.class)
@ActiveProfiles("test")
class SmartTimeClockApiApplicationTests {

	@Test
	void contextLoads() {
	}
}