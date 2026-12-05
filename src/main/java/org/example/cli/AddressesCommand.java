package org.example.cli;

import java.util.List;
import org.example.model.Address;
import org.example.service.AddressService;

public class AddressesCommand implements ConsoleCommand {
    private final ConsoleIO io;
    private final AddressService addresses;

    public AddressesCommand(ConsoleIO io, AddressService addresses) { this.io = io; this.addresses = addresses; }

    @Override public String label() { return "Addresses"; }

    @Override
    public void execute() {
        List<Address> list = addresses.listAddresses();
        for (int i = 0; i < list.size(); i++) {
            Address a = list.get(i);
            io.printf("%d) %s - %s, %s, %s (%s)%n", i + 1, a.label(), a.recipient(), a.street(), a.city(), a.postalCode());
        }
        switch (io.ask("a=add, e=edit, d=delete, other=back: ")) {
            case "a" -> { addresses.addAddress(readAddress()); io.println("Address added."); }
            case "e" -> { addresses.editAddress(readIndex(), readAddress()); io.println("Address updated."); }
            case "d" -> { addresses.deleteAddress(readIndex()); io.println("Address deleted."); }
            default -> { }
        }
    }

    private Address readAddress() {
        return new Address(io.ask("Label: "), io.ask("Recipient: "), io.ask("Street: "), io.ask("City: "), io.ask("Postal code: "));
    }

    private int readIndex() { return io.askInt("Number: ") - 1; }
}
