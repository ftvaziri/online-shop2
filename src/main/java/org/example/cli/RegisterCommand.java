package org.example.cli;

import org.example.model.User;
import org.example.service.RegistrationService;

public class RegisterCommand implements ConsoleCommand {
    private final ConsoleIO io;
    private final RegistrationService registration;

    public RegisterCommand(ConsoleIO io, RegistrationService registration) { this.io = io; this.registration = registration; }

    @Override public String label() { return "Register"; }

    @Override
    public void execute() {
        User u = registration.register(io.ask("Full name: "), io.ask("Email: "), io.ask("Phone: "), io.ask("Password: "));
        io.println("Registered " + u.email().value() + ". You can log in now.");
    }
}
