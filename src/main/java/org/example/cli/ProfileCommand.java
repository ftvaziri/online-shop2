package org.example.cli;

import org.example.model.User;
import org.example.service.ProfileService;

public class ProfileCommand implements ConsoleCommand {
    private final ConsoleIO io;
    private final ProfileService profile;

    public ProfileCommand(ConsoleIO io, ProfileService profile) { this.io = io; this.profile = profile; }

    @Override public String label() { return "Profile"; }

    @Override
    public void execute() {
        User u = profile.viewProfile();
        io.printf("Name: %s%nEmail: %s%nPhone: %s%n", u.fullName(), u.email().value(), u.phone().value());
        if (io.ask("Edit? (y/N): ").equalsIgnoreCase("y")) {
            profile.updateProfile(io.ask("Full name: "), io.ask("Phone: "));
            io.println("Profile updated.");
        }
    }
}
