package org.example.service;

import java.util.Optional;
import org.example.model.ResetToken;

public interface ResetTokenStore {
    void put(String token, ResetToken resetToken);
    Optional<ResetToken> find(String token);
    void remove(String token);
}
