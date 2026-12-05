package org.example.cli;

import org.example.model.User;
import org.example.service.Authenticator;

public class LoginCommand implements ConsoleCommand {
    private final ConsoleIO io;
    private final Authenticator auth;

    public LoginCommand(ConsoleIO io, Authenticator auth) { this.io = io; this.auth = auth; }

    @Override public String label() { return "Login"; }

    @Override
    public void execute() {
        User u = auth.login(io.ask("Email: "), io.ask("Password: "));
        io.println("Welcome, " + u.fullName() + "!");
    }
}
