package org.example.model;


public record Address(String label, String recipient, String street, String city, String postalCode) {
    public Address {
        requireText(label, "label");
        requireText(recipient, "recipient");
        requireText(street, "street");
        requireText(city, "city");
        requireText(postalCode, "postal code");
        postalCode = postalCode.trim();
        if (!postalCode.matches("\\d{5,10}")) throw new IllegalArgumentException("Invalid postal code");
        label = label.trim(); recipient = recipient.trim(); street = street.trim(); city = city.trim();
    }

    private static void requireText(String s, String name) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException("Address " + name + " is required");
    }
}
