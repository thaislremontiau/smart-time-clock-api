package com.smart_time_clock_api.utils;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import api.utils.PasswordUtils;

public class PasswordUtilsTest {
    private static final String password = "123456";
    private final BCryptPasswordEncoder bCryptEncoder = new BCryptPasswordEncoder();

    @Test
    public void testPasswordNull() throws Exception {
        assertNull(PasswordUtils.generateBCrypt(null));
    }

    @Test
    public void testGenerateHashPassword() throws Exception {
        String hash = PasswordUtils.generateBCrypt(password);

        assertTrue(bCryptEncoder.matches(password, hash));
    }
}
