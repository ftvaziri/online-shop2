package org.example.service;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.UUID;
import org.example.model.Email;
import org.example.model.PhoneNumber;
import org.example.model.User;
import org.example.model.UserId;
import org.example.model.UserRole;

public class RegistrationService {
    private final UserRepository users;
    private final PasswordHasher hasher;
    private final PasswordPolicy policy;
    private final Clock clock;

    public RegistrationService(UserRepository users, PasswordHasher hasher, PasswordPolicy policy, Clock clock) {
        this.users = users;
        this.hasher = hasher;
        this.policy = policy;
        this.clock = clock;
    }

    public User register(String fullName, String email, String phone, String password) {
        return create(fullName, email, phone, password, UserRole.CUSTOMER);
    }

    public User registerAdmin(String fullName, String email, String phone, String password) {
        return create(fullName, email, phone, password, UserRole.ADMIN);
    }

    private User create(String fullName, String email, String phone, String password, UserRole role) {
        Email e = new Email(email);
        PhoneNumber p = new PhoneNumber(phone);
        policy.validate(password);
        if (users.existsByEmail(e)) throw new ServiceException("Email is already registered");
        User user = new User(new UserId(UUID.randomUUID().toString()), fullName, e, p,
                hasher.hash(password), role, LocalDateTime.now(clock));
        users.save(user);
        return user;
    }
}
