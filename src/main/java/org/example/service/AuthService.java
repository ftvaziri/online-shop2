package org.example.service;

import java.util.Optional;
import org.example.model.Email;
import org.example.model.User;

/** Authentication and session state only. */
public class AuthService implements Authenticator, CurrentUserProvider {
    private final UserRepository users;
    private final PasswordHasher hasher;
    private User currentUser;

    public AuthService(UserRepository users, PasswordHasher hasher) {
        this.users = users;
        this.hasher = hasher;
    }

    @Override
    public User login(String email, String password) {
        Optional<User> found = Optional.empty();
        try { found = users.findByEmail(new Email(email)); } catch (IllegalArgumentException ignored) { }
        User user = found.filter(User::isActive)
                .filter(u -> hasher.matches(password, u.passwordHash()))
                .orElseThrow(() -> new ServiceException("Invalid email or password"));
        currentUser = user;
        return user;
    }

    @Override public void logout() { currentUser = null; }

    @Override public Optional<User> currentUser() { return Optional.ofNullable(currentUser); }

    @Override
    public User requireLoggedIn() {
        if (currentUser == null) throw new ServiceException("Login required");
        return currentUser;
    }
}
