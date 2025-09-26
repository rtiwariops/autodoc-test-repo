package com.example.demo;

import java.util.regex.Pattern;

public class EmailValidator {
    private static final String EMAIL_PATTERN =
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    private static final Pattern pattern = Pattern.compile(EMAIL_PATTERN);

    public static boolean validate(String email) {
        if (email == null) {
            return false;
        }
        return pattern.matcher(email).matches();
    }

    public static String normalizeEmail(String email) {
        if (email == null) {
            return null;
        }
        return email.toLowerCase().trim();
    }

    public static String extractDomain(String email) {
        if (!validate(email)) {
            return null;
        }
        return email.substring(email.indexOf('@') + 1);
    }

    public static boolean isCompanyEmail(String email) {
        if (!validate(email)) {
            return false;
        }
        String domain = extractDomain(email);
        return !domain.contains("gmail.com") &&
               !domain.contains("yahoo.com") &&
               !domain.contains("hotmail.com");
    }
}
