package org.example.cli;

import org.example.service.PasswordResetService;

public class ForgotPasswordCommand implements ConsoleCommand {
    private final ConsoleIO io;
    private final PasswordResetService reset;

    public ForgotPasswordCommand(ConsoleIO io, PasswordResetService reset) { this.io = io; this.reset = reset; }

    @Override public String label() { return "Forgot password"; }

    @Override
    public void execute() {
        reset.requestPasswordReset(io.ask("Email: ")).ifPresent(t -> io.println("[simulated e-mail] reset token: " + t));
        io.println("If the email exists, a reset token has been sent.");
        String token = io.ask("Token (blank to cancel): ");
        if (token == null || token.isBlank()) return;
        reset.resetPassword(token.trim(), io.ask("New password: "));
        io.println("Password changed.");
    }
}
