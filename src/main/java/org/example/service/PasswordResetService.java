package org.example.service;

import java.time.Clock;
import java.util.Optional;
import java.util.UUID;
import org.example.model.Email;
import org.example.model.ResetToken;
import org.example.model.User;

public class PasswordResetService {
    private static final long RESET_TTL_SECONDS = 15 * 60;

    private final UserRepository users;
    private final ResetTokenStore tokens;
    private final PasswordHasher hasher;
    private final PasswordPolicy policy;
    private final Clock clock;

    public PasswordResetService(UserRepository users, ResetTokenStore tokens, PasswordHasher hasher,
                                PasswordPolicy policy, Clock clock) {
        this.users = users;
        this.tokens = tokens;
        this.hasher = hasher;
        this.policy = policy;
        this.clock = clock;
    }

    public Optional<String> requestPasswordReset(String email) {
        Email e;
        try { e = new Email(email); } catch (IllegalArgumentException ex) { return Optional.empty(); }
        Optional<User> user = users.findByEmail(e).filter(User::isActive);
        if (user.isEmpty()) return Optional.empty();
        String token = UUID.randomUUID().toString();
        tokens.put(token, new ResetToken(e, clock.instant().plusSeconds(RESET_TTL_SECONDS)));
        return Optional.of(token);
    }

    public void resetPassword(String token, String newPassword) {
        ResetToken t = tokens.find(token).orElse(null);
        if (t == null || clock.instant().isAfter(t.expiresAt())) {
            tokens.remove(token);
            throw new ServiceException("Invalid or expired reset token");
        }
        policy.validate(newPassword);
        User user = users.findByEmail(t.email())
                .orElseThrow(() -> new ServiceException("Invalid or expired reset token"));
        user.changePasswordHash(hasher.hash(newPassword));
        tokens.remove(token);
    }
}
