package org.example.cli;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.example.service.CurrentUserProvider;
import org.example.service.ServiceException;

/** Menu loop only: renders the menu and dispatches to the registered commands (OCP). */
public class ConsoleApp {
    private static final int ITEMS_PER_ROW = 6;

    private final ConsoleIO io;
    private final CurrentUserProvider session;
    private final Map<String, ConsoleCommand> commands = new LinkedHashMap<>();

    public ConsoleApp(ConsoleIO io, CurrentUserProvider session, List<ConsoleCommand> commandList) {
        this.io = io;
        this.session = session;
        int n = 1;
        for (ConsoleCommand c : commandList) commands.put(String.valueOf(n++), c);
    }

    public void run() {
        while (true) {
            printMenu();
            String choice = io.ask("> ");
            if (choice == null || choice.equals("0")) return;
            ConsoleCommand command = commands.get(choice);
            if (command == null) { io.println("Unknown option."); continue; }
            try {
                command.execute();
            } catch (ServiceException | IllegalArgumentException | IndexOutOfBoundsException e) {
                io.println("Error: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        io.println();
        io.println("=== Online Shop ===" + session.currentUser().map(u -> "  (logged in: " + u.fullName() + ")").orElse(""));
        List<String> items = new ArrayList<>();
        commands.forEach((key, cmd) -> items.add(key + " " + cmd.label()));
        items.add("0 Exit");
        for (int i = 0; i < items.size(); i += ITEMS_PER_ROW)
            io.println(String.join("  ", items.subList(i, Math.min(i + ITEMS_PER_ROW, items.size()))));
    }
}
