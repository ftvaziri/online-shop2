package org.example.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.example.model.Email;
import org.example.model.User;

public class InMemoryUserRepository implements UserRepository {
    private final Map<Email, User> byEmail = new HashMap<>();

    @Override public Optional<User> findByEmail(Email email) { return Optional.ofNullable(byEmail.get(email)); }
    @Override public boolean existsByEmail(Email email) { return byEmail.containsKey(email); }
    @Override public void save(User user) { byEmail.put(user.email(), user); }
}
