package org.example.managers;

import org.example.commands.Command;
import org.example.commands.CommandWithArgs;
import org.example.exceptions.NotEnoughArgumentsException;
import org.example.exceptions.ThereIsNoCommandException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class CommandManager {
    private final Map<String, Command> Commands = new HashMap<>();
    private final List<String> History = new ArrayList<>();

    public void detectCommand(String pattern) throws ThereIsNoCommandException, NotEnoughArgumentsException {
        String[] args = pattern.split(" +");
        String commandName = args[0];
        if (!Commands.containsKey(args[0])) throw new ThereIsNoCommandException();
        if (args.length == 1) {
            Commands.get(commandName).execute(args);
            addNewCommandToHistory(Commands.get(commandName));
        } else if (args.length == 2 && Commands.get(commandName) instanceof CommandWithArgs) {
            Commands.get(commandName).execute(args);
            addNewCommandToHistory(Commands.get(commandName));
        } else {
            throw new NotEnoughArgumentsException();
        }
    }

    public Map<String, Command> getCommands() {
        return Commands;
    }

    public List<String> getHistory() {
        return History;
    }

    public void addNewElement(String key, Command command) {
        Commands.put(key, command);
    }

    public void addNewCommandToHistory(Command command) {
        History.add(command.getName());
    }
}
