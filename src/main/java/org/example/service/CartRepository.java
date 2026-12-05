package org.example.service;

import org.example.model.Cart;
import org.example.model.UserId;

public interface CartRepository {
    Cart findOrCreate(UserId userId);
}
