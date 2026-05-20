package com.lsbs.util;

import javax.servlet.http.HttpSession;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Utility for CSRF token generation and validation.
 */
public class CSRFTokenUtil {
    
    private static final String CSRF_TOKEN_SESSION_KEY = "_csrf_token";
    private static final int TOKEN_LENGTH = 32;
    private static final SecureRandom secureRandom = new SecureRandom();

    /**
     * Generates a new CSRF token and stores it in session.
     */
    public static String generateToken(HttpSession session) {
        byte[] tokenBytes = new byte[TOKEN_LENGTH];
        secureRandom.nextBytes(tokenBytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
        session.setAttribute(CSRF_TOKEN_SESSION_KEY, token);
        return token;
    }

    /**
     * Gets the existing CSRF token from session, or generates a new one.
     */
    public static String getOrGenerateToken(HttpSession session) {
        String token = (String) session.getAttribute(CSRF_TOKEN_SESSION_KEY);
        if (token == null) {
            token = generateToken(session);
        }
        return token;
    }

    /**
     * Validates the CSRF token from request.
     */
    public static boolean validateToken(HttpSession session, String tokenFromRequest) {
        if (tokenFromRequest == null || tokenFromRequest.trim().isEmpty()) {
            return false;
        }
        
        String sessionToken = (String) session.getAttribute(CSRF_TOKEN_SESSION_KEY);
        if (sessionToken == null) {
            return false;
        }
        
        return sessionToken.equals(tokenFromRequest);
    }
}
