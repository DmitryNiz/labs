package org.example.commands;

import org.example.managers.CommandManager;

public class Help extends Command {
    private final CommandManager commandManager;

    public Help(CommandManager commandManager) {
        super("help", "вывести справку по доступным командам");
        this.commandManager = commandManager;
    }

    @Override
    public void execute(String[] args) {
        commandManager.getCommands().forEach((key, element) -> {
            System.out.println(key + " : " + element.getDescription());
        });
    }
}
