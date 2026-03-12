package org.example.commands;

import org.example.Runner.Runner;

/**
 * Команда прекращающая работу программы.
 * Наследуется от Command.
 *
 * @author DmitryNiz
 * @see Command
 */
public class Exit extends Command {

    public Exit() {
        super("exit", "завершить программу (без сохранения в файл)");
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        Runner.setExitParameterTrue();
    }
}
