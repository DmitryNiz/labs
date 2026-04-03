package org.example.Runner;

import com.influxdb.v3.client.InfluxDBClient;
import org.example.exceptions.ThereIsNoCommandException;
import org.example.managers.CommandManager;
import org.example.managers.InfluxDBManager;

import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Главный класс приложения, управляющий циклом выполнения команд.
 * Отвечает за чтение пользовательского ввода и запуск соответствующих команд.
 */
public class Runner {

    private CommandManager commandManager;
    private static Scanner scanner = new Scanner(System.in);
    private boolean exitParameter = false;
    private static boolean consoleMode = true;
    private InfluxDBManager influxDBManager;



    public Runner(CommandManager commandManager, InfluxDBManager influxDBManager) {
        this.commandManager = commandManager;
        this.influxDBManager = influxDBManager;
    }

    /**
     * Запускает основной цикл обработки команд в консольном режиме.
     * Обрабатывает различные исключения при вводе команд.
     */
    public void ConsoleMode() {
        try {
            while (!exitParameter) {
                try {
                    System.out.print("Введите команду:");
                    commandManager.detectCommand(scanner.nextLine().trim(), scanner);
                } catch (ThereIsNoCommandException e) {
                    System.out.println("Нет такой команды");
                }
            }
        } catch (NoSuchElementException e) {
            //ignore
        } catch (Exception e) {
            //ignore
        }
    }

    /**
     * Устанавливает флаг завершения программы
     */
    public void setExitParameterTrue() {
        try (InfluxDBClient client = InfluxDBClient.getInstance(influxDBManager.getHost(), influxDBManager.getToken(), "Metrics")) {
            influxDBManager.writeiInDB(client);
        } catch (Exception e) {
            //
        } finally {
            influxDBManager.stopFlushing();
            exitParameter = true;
        }
    }

    /**
     * @return глобальный сканер
     */
    public static Scanner getScanner() {
        return scanner;
    }

    /**
     * @param consoleMode режим работы
     */
    public static void setConsoleMode(boolean consoleMode) {
        Runner.consoleMode = consoleMode;
    }

    /**
     * @return true если консольный режим
     */
    public static boolean getConsoleMode() {
        return consoleMode;
    }
}