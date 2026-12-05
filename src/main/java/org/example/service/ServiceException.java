package org.example.service;

/** Business-rule failure (duplicate e-mail, bad credentials, insufficient stock, ...). Part of the contracts. */
public class ServiceException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ServiceException(String message) { super(message); }
}
