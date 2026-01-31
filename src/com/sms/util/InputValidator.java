package com.sms.util;

public class InputValidator {

    public static boolean isValidName(String input) {
        return input != null && input.matches("[a-zA-Z ]+");
    }
}


