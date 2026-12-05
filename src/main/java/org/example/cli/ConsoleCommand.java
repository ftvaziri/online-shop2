package org.example.cli;

/** One menu entry. Menu numbers are assigned by ConsoleApp from list order. */
public interface ConsoleCommand {
    String label();
    void execute();
}
