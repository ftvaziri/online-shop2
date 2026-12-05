package org.example.service;

import org.example.model.PhoneNumber;
import org.example.model.User;

public class ProfileService {
    private final CurrentUserProvider session;

    public ProfileService(CurrentUserProvider session) { this.session = session; }

    public User viewProfile() { return session.requireLoggedIn(); }

    public User updateProfile(String fullName, String phone) {
        User u = session.requireLoggedIn();
        u.updateProfile(fullName, new PhoneNumber(phone));
        return u;
    }
}
