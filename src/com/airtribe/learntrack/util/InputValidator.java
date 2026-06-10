package com.airtribe.learntrack.util;

public class InputValidator {

    public static boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        if (isNullOrEmpty(email)) return false;
        return email.contains("@") && email.contains(".");
    }

    public static boolean isPositiveNumber(int value) {
        return value > 0;
    }
}
