package org.example.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.example.model.ResetToken;

public class InMemoryResetTokenStore implements ResetTokenStore {
    private final Map<String, ResetToken> tokens = new HashMap<>();

    @Override public void put(String token, ResetToken resetToken) { tokens.put(token, resetToken); }
    @Override public Optional<ResetToken> find(String token) { return Optional.ofNullable(tokens.get(token)); }
    @Override public void remove(String token) { tokens.remove(token); }
}
