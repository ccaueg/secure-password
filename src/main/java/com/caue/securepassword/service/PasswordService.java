package com.caue.securepassword.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class PasswordService {
    public List<String> validatePassword(String password) {
        List<String> failures = new ArrayList<>();
        
        validateLength(password, failures);
        validateCase(password, failures);
        validateNumber(password, failures);
        validateSpecialChar(password, failures);

        return failures;
    }

    private void validateLength(String password, List<String> failures) {
        if (password != null && password.length() < 8) {
            failures.add("Password must be at least 8 characters long.");
        }
    }

    private void validateCase(String password, List<String> failures) {
        if (!Pattern.matches(".*[A-Z].*", password)) {
            failures.add("Password must contain at least one uppercase letter.");
        }

        if (!Pattern.matches(".*[a-z].*", password)) {
            failures.add("Password must contain at least one lowercase letter.");
        }
    }

    private void validateNumber(String password, List<String> failures) {
        if (!Pattern.matches(".*[0-9].*", password)) {
            failures.add("Password must contain at least one number.");
        }
    }

    private void validateSpecialChar(String password, List<String> failures) {
        if (!Pattern.matches(".*\\W.*", password)) {
            failures.add("Password must contain at least one special character.");
        }
    }
}
