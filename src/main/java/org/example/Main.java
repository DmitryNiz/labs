package org.example;

import com.influxdb.v3.client.InfluxDBClient;
import org.example.Runner.Runner;
import org.example.commands.*;
import org.example.components.StudyGroup;
import org.example.managers.CollectionManager;
import org.example.managers.CommandManager;
import org.example.managers.InfluxDBManager;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class Main {
    public static void main(String[] args) {

        final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();;
        String filePath = System.getenv("STUDENTS_FILE_PATH");


        if (filePath == null || filePath.isEmpty()) {
            System.out.println("Переменная окружения STUDENTS_FILE_PATH не задана!");
            System.exit(1);
        }

        CollectionManager collectionManager = new CollectionManager(filePath);
        collectionManager.readOutOfFile();
        StudyGroup.setCount(collectionManager.getMaxId());

        CommandManager commandManager = new CommandManager();
        InfluxDBManager influxDBLoader = new InfluxDBManager(commandManager, scheduler);
        Runner runner = new Runner(commandManager, influxDBLoader);

        commandManager.addNewElement("help", new Help(commandManager));
        commandManager.addNewElement("exit", new Exit(runner));
        commandManager.addNewElement("history", new History(commandManager));
        commandManager.addNewElement("add", new Add(collectionManager, runner));
        commandManager.addNewElement("show", new Show(collectionManager));
        commandManager.addNewElement("info", new Info(collectionManager));
        commandManager.addNewElement("remove_by_id", new Remove(collectionManager));
        commandManager.addNewElement("remove_lower", new RemoveLower(collectionManager));
        commandManager.addNewElement("clear", new Clear(collectionManager));
        commandManager.addNewElement("update", new Update(collectionManager));
        commandManager.addNewElement("min_by_group_admin", new MinByGroupAdmin(collectionManager));
        commandManager.addNewElement("print_field_descending_students_count", new PrintFieldDescendingStudentsCount(collectionManager));
        commandManager.addNewElement("print_descending", new PrintDescending(collectionManager));
        commandManager.addNewElement("execute_script", new ExecuteScript(collectionManager, commandManager));
        commandManager.addNewElement("save", new Save(collectionManager));
        commandManager.addNewElement("add_if_max", new AddIfMax(collectionManager));



        try (InfluxDBClient client = InfluxDBClient.getInstance(influxDBLoader.getHost(), influxDBLoader.getToken(), "Metrics")) {
            influxDBLoader.queryData(client);
            scheduler.scheduleAtFixedRate(() -> {
                influxDBLoader.writeiInDB(client);
            }, 0, 30, TimeUnit.SECONDS);
            runner.ConsoleMode();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            influxDBLoader.stopFlushing();
        }
    }
}