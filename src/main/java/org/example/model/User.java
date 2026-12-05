package org.example.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class User {
    private final UserId id;
    private final Email email;
    private final LocalDateTime createdAt;
    private final UserRole role;
    private String fullName;
    private PhoneNumber phone;
    private String passwordHash;
    private boolean active;
    private final List<Address> addresses = new ArrayList<>();

    public User(UserId id, String fullName, Email email, PhoneNumber phone, String passwordHash,
                UserRole role, LocalDateTime createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.passwordHash = passwordHash;
        this.role = role;
        this.createdAt = createdAt;
        this.active = true;
        checkRep();
    }

    private void checkRep() {
        assert id != null && email != null && role != null && createdAt != null && passwordHash != null : "null field";
        assert fullName != null && !fullName.isBlank() : "blank name";
        assert !addresses.contains(null) : "null address";
        assert addresses.stream().distinct().count() == addresses.size() : "duplicate address";
    }

    public UserId id() { return id; }
    public Email email() { return email; }
    public PhoneNumber phone() { return phone; }
    public String fullName() { return fullName; }
    public UserRole role() { return role; }
    public boolean isActive() { return active; }
    public LocalDateTime createdAt() { return createdAt; }
    public String passwordHash() { return passwordHash; }

    public List<Address> addresses() { return List.copyOf(addresses); }


    public void updateProfile(String newName, PhoneNumber newPhone) {
        if (newName == null || newName.isBlank()) throw new IllegalArgumentException("Name is required");
        if (newPhone == null) throw new IllegalArgumentException("Phone is required");
        this.fullName = newName.trim();
        this.phone = newPhone;
        checkRep();
    }

    public void changePasswordHash(String newHash) {
        if (newHash == null) throw new IllegalArgumentException("Hash required");
        this.passwordHash = newHash;
        checkRep();
    }


    public void addAddress(Address address) {
        if (address == null) throw new IllegalArgumentException("Address required");
        if (addresses.contains(address)) throw new IllegalArgumentException("Address already exists");
        addresses.add(address);
        checkRep();
    }


    public void replaceAddress(int index, Address address) {
        if (address == null) throw new IllegalArgumentException("Address required");
        if (index < 0 || index >= addresses.size()) throw new IndexOutOfBoundsException("No such address");
        if (addresses.contains(address) && !addresses.get(index).equals(address))
            throw new IllegalArgumentException("Address already exists");
        addresses.set(index, address);
        checkRep();
    }

    public void removeAddress(int index) {
        if (index < 0 || index >= addresses.size()) throw new IndexOutOfBoundsException("No such address");
        addresses.remove(index);
        checkRep();
    }
}
