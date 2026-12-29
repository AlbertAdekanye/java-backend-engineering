package com.codewithkanye;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class PasswordEncoderTest {

    @Test
    void shouldHashAndVerifyPassword() {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String rawPassword = "Albert@123";

        String hashedPassword = encoder.encode(rawPassword);

        System.out.println("Hashed password: " + hashedPassword);

        assertNotEquals(rawPassword, hashedPassword);

        assertTrue(encoder.matches(rawPassword, hashedPassword));

        assertFalse(encoder.matches("WrongPassword", hashedPassword));
    }
}