package com.smart_time_clock_api.validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import api.validation.ABNValidator;

class ABNValidatorTest {

    private final ABNValidator validator = new ABNValidator();

    @Test
    void shouldAcceptValidAbn() {
        assertTrue(validator.isValid("51824753556", null));
    }

    @Test
    void shouldRejectInvalidAbn() {
        assertFalse(validator.isValid("12345678901", null));
    }

    @Test
    void shouldRejectShortAbn() {
        assertFalse(validator.isValid("123456", null));
    }

    @Test
    void shouldRejectLetters() {
        assertFalse(validator.isValid("ABCDEFGHIJK", null));
    }

    @Test
    void shouldRejectAllZeros() {
        assertFalse(validator.isValid("00000000000", null));
    }
}