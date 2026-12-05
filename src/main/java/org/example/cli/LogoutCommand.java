package org.example.cli;

import org.example.service.Authenticator;

public class LogoutCommand implements ConsoleCommand {
    private final ConsoleIO io;
    private final Authenticator auth;

    public LogoutCommand(ConsoleIO io, Authenticator auth) { this.io = io; this.auth = auth; }

    @Override public String label() { return "Logout"; }

    @Override
    public void execute() {
        auth.logout();
        io.println("Logged out.");
    }
}
