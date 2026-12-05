package org.example.service;

public interface PasswordPolicy {
    /** @throws IllegalArgumentException if the password is not acceptable */
    void validate(String password);
}
