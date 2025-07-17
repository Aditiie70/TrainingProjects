package com.example.assetManagementReact;


import com.example.assetManagementReact.security.JwtUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JwtUtilTest {

    JwtUtil jwtUtil = new JwtUtil();

    @Test
    public void testGenerateTokenAndExtractEmail() {
        String email = "test@hexa.com";
        String token = jwtUtil.generateToken(email);

        assertNotNull(token);
        assertTrue(token.startsWith("eyJ"));  

        String extractedEmail = jwtUtil.extractEmail(token);
        assertEquals(email, extractedEmail);
    }

    @Test
    public void testValidateToken() {
        String email = "aditi@hexa.com";
        String token = jwtUtil.generateToken(email);

        boolean isValid = jwtUtil.validateToken(token, email);
        assertTrue(isValid);
    }

    @Test
    public void testInvalidToken() {
        String validEmail = "user@domain.com";
        String token = jwtUtil.generateToken(validEmail);

        boolean result = jwtUtil.validateToken(token, "wrong@domain.com");
        assertFalse(result);
    }
}
