package org.example.service;

public class DefaultPasswordPolicy implements PasswordPolicy {
    @Override
    public void validate(String password) {
        if (password == null || password.length() < 8
                || password.chars().noneMatch(Character::isLetter)
                || password.chars().noneMatch(Character::isDigit))
            throw new IllegalArgumentException("Password must be at least 8 characters with a letter and a digit");
    }
}
