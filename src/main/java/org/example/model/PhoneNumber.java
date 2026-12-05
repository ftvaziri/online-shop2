package org.example.model;


public record PhoneNumber(String value) {
    public PhoneNumber {
        if (value == null) throw new IllegalArgumentException("Phone is required");
        value = value.trim();
        if (!value.matches("\\+?\\d{10,15}")) throw new IllegalArgumentException("Invalid phone number");
    }
}
