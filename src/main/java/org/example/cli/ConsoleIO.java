package org.example.cli;

import java.io.PrintStream;
import java.util.Scanner;

/** All console input/output in one place so commands never touch Scanner/PrintStream directly. */
public class ConsoleIO {
    private final Scanner in;
    private final PrintStream out;

    public ConsoleIO(Scanner in, PrintStream out) { this.in = in; this.out = out; }

    public String ask(String prompt) {
        out.print(prompt);
        return in.hasNextLine() ? in.nextLine() : null;
    }

    public int askInt(String prompt) {
        try { return Integer.parseInt(ask(prompt).trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("A number is required"); }
    }

    public void println() { out.println(); }
    public void println(String s) { out.println(s); }
    public void printf(String format, Object... args) { out.printf(format, args); }
}
