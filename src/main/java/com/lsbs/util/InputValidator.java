package com.lsbs.util;

import java.util.regex.Pattern;

/**
 * Utility class for comprehensive input validation.
 */
public class InputValidator {
    
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    
    private static final Pattern PHONE_PATTERN = 
        Pattern.compile("^[0-9]{10,15}$");
    
    private static final Pattern PASSWORD_MIN_LENGTH = 
        Pattern.compile("^.{8,}$");
    
    private static final Pattern PASSWORD_UPPERCASE = 
        Pattern.compile("[A-Z]");
    
    private static final Pattern PASSWORD_LOWERCASE = 
        Pattern.compile("[a-z]");
    
    private static final Pattern PASSWORD_DIGIT = 
        Pattern.compile("[0-9]");
    
    private static final Pattern PASSWORD_SPECIAL = 
        Pattern.compile("[!@#$%^&*()_+\\-=\\[\\]{};':\",./<>?]");

    /**
     * Validates email format.
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Validates phone number (10-15 digits).
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * Validates password strength.
     * Requirements: Min 8 chars, 1 uppercase, 1 lowercase, 1 digit, 1 special char
     */
    public static boolean isStrongPassword(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        
        return PASSWORD_MIN_LENGTH.matcher(password).matches() &&
               PASSWORD_UPPERCASE.matcher(password).find() &&
               PASSWORD_LOWERCASE.matcher(password).find() &&
               PASSWORD_DIGIT.matcher(password).find() &&
               PASSWORD_SPECIAL.matcher(password).find();
    }

    /**
     * Get password strength error message.
     */
    public static String getPasswordStrengthError(String password) {
        if (password == null || password.isEmpty()) {
            return "Password is required.";
        }
        
        StringBuilder errors = new StringBuilder();
        
        if (password.length() < 8) {
            errors.append("Password must be at least 8 characters long. ");
        }
        if (!PASSWORD_UPPERCASE.matcher(password).find()) {
            errors.append("Password must contain at least one uppercase letter. ");
        }
        if (!PASSWORD_LOWERCASE.matcher(password).find()) {
            errors.append("Password must contain at least one lowercase letter. ");
        }
        if (!PASSWORD_DIGIT.matcher(password).find()) {
            errors.append("Password must contain at least one digit. ");
        }
        if (!PASSWORD_SPECIAL.matcher(password).find()) {
            errors.append("Password must contain at least one special character (!@#$%^&*). ");
        }
        
        return errors.length() > 0 ? errors.toString().trim() : "";
    }

    /**
     * Validates full name (not empty, length > 2).
     */
    public static boolean isValidFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return false;
        }
        return fullName.trim().length() >= 2 && fullName.trim().length() <= 100;
    }

    /**
     * Sanitizes input to prevent basic XSS.
     */
    public static String sanitizeInput(String input) {
        if (input == null) {
            return "";
        }
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    /**
     * Checks if string is null or empty.
     */
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * Validates minimum length.
     */
    public static boolean hasMinLength(String value, int minLength) {
        return value != null && value.trim().length() >= minLength;
    }

    /**
     * Validates maximum length.
     */
    public static boolean hasMaxLength(String value, int maxLength) {
        return value == null || value.length() <= maxLength;
    }
}
