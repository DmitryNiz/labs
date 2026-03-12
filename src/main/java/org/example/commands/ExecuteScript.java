package org.example.commands;

import org.example.Runner.Runner;
import org.example.exceptions.EmptyFileException;
import org.example.exceptions.ExecuteRecursionException;
import org.example.managers.CollectionManager;
import org.example.managers.CommandManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Команда исполняющая программу.
 * Наследуется от CommandWithArgs.
 *
 * @author DmitryNiz
 * @see CommandWithArgs
 */
public class ExecuteScript extends CommandWithArgs {
    private CommandManager commandManager;

    public ExecuteScript(CollectionManager collectionManager, CommandManager commandManager) {
        super("execute_script", "считать и исполнить скрипт из указанного файла. В скрипте содержатся команды в таком же виде, в котором их вводит пользователь в интерактивном режиме.", collectionManager);
        this.commandManager = commandManager;
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        Runner.setConsoleMode(false);
        try {
            Scanner scanner = new Scanner(new File(args[1]));
            if (!scanner.hasNextLine()) throw new EmptyFileException();
            do {
                String line = scanner.nextLine().trim();
                if (line.contains(args[0] + " " + args[1])) throw new ExecuteRecursionException();
                commandManager.detectCommand(line, scanner);
            } while (scanner.hasNextLine());
        } catch (EmptyFileException e) {
            System.out.println("Файл пуст");
        } catch (FileNotFoundException e) {
            System.out.println("Нет файла");
        } catch (NoSuchElementException e) {
            System.out.println("Код в файле не полон");
        } catch (ExecuteRecursionException e) {
            System.out.println("Обнаружена рекурсия в файле");
        } finally {
            Runner.setConsoleMode(true);
        }
    }
}
