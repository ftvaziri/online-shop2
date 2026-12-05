package org.example.model;

import java.time.Instant;

public record ResetToken(Email email, Instant expiresAt) { }
