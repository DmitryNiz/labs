package org.example.commands;

import org.example.managers.CommandManager;

import java.util.List;

public class History extends Command {
    private final CommandManager commandManager;

    public History(CommandManager commandManager) {
        super("history", "вывести последние 11 команд (без их аргументов)");
        this.commandManager = commandManager;
    }

    @Override
    public void execute(String[] args) {
        List<String> history = this.commandManager.getHistory();
        for (int i = 0; i < 11; i++) {
            if (history.size() > i) {
                System.out.println(i + 1 + ":" + history.get(i));
            } else {
                break;
            }
        }
    }
}
