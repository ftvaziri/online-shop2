package org.example.service;

import java.util.Optional;
import org.example.model.Email;
import org.example.model.User;

public interface UserRepository {
    Optional<User> findByEmail(Email email);
    boolean existsByEmail(Email email);
    void save(User user);
}
