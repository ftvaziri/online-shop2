package org.example.service;

import java.util.List;
import org.example.model.Address;

public class AddressService {
    private final CurrentUserProvider session;

    public AddressService(CurrentUserProvider session) { this.session = session; }

    public List<Address> listAddresses() { return session.requireLoggedIn().addresses(); }
    public void addAddress(Address address) { session.requireLoggedIn().addAddress(address); }
    public void editAddress(int index, Address address) { session.requireLoggedIn().replaceAddress(index, address); }
    public void deleteAddress(int index) { session.requireLoggedIn().removeAddress(index); }
}
