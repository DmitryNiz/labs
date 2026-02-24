package org.example.Runner;

import org.example.exceptions.NotEnoughArgumentsException;
import org.example.exceptions.ThereIsNoCommandException;
import org.example.managers.CommandManager;

import java.util.Scanner;

public class Runner {

    private CommandManager commandManager;
    private static Scanner scanner = new Scanner(System.in);
    private static boolean exitParameter = false;

    public Runner(CommandManager commandManager) {
        this.commandManager = commandManager;
    }

    public void start() {

        while (!exitParameter) {
            try {
                System.out.print("Введите команду:");
                commandManager.detectCommand(scanner.nextLine().trim());
            } catch (ThereIsNoCommandException e) {
                System.out.println("Нет такой команды");
            } catch (NotEnoughArgumentsException e) {
                System.out.println("Неточное число аргументов аргументов");
            }
        }
    }

    public static void setExitParameterTrue() {
        exitParameter = true;
    }

    public static Scanner getScanner() {
        return scanner;
    }
}
