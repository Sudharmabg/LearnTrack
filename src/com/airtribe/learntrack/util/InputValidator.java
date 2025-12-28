package com.airtribe.learntrack.util;

public class InputValidator {
    
    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean isPositiveInteger(int number) {
        return number > 0;
    }
}