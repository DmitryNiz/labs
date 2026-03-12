package org.example.commands;

import org.example.managers.CommandManager;

/**
 * Команда выводящая имя и описание всех команд.
 * Наследуется от Command.
 *
 * @author DmitryNiz
 * @see Command
 */
public class Help extends Command {
    private final CommandManager commandManager;

    public Help(CommandManager commandManager) {
        super("help", "вывести справку по доступным командам");
        this.commandManager = commandManager;
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        commandManager.getCommands().forEach((key, element) -> {
            System.out.println(key + " : " + element.getDescription());
        });
    }
}
