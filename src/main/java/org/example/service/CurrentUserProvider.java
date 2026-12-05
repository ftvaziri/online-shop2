package org.example.service;

import java.util.Optional;
import org.example.model.User;

public interface CurrentUserProvider {
    Optional<User> currentUser();
    User requireLoggedIn();
}
