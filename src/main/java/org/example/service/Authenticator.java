package org.example.service;

import org.example.model.User;

public interface Authenticator {
    User login(String email, String password);
    void logout();
}
