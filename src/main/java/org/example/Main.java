package org.example;

import com.influxdb.v3.client.InfluxDBClient;
import org.example.Runner.Runner;
import org.example.commands.*;
import org.example.components.StudyGroup;
import org.example.managers.CollectionManager;
import org.example.managers.CommandManager;
import org.example.managers.InfluxDBManager;


public class Main {
    public static void main(String[] args) {

        String filePath = System.getenv("STUDENTS_FILE_PATH");


        if (filePath == null || filePath.isEmpty()) {
            System.out.println("Переменная окружения STUDENTS_FILE_PATH не задана!");
            System.exit(1);
        }

        CollectionManager collectionManager = new CollectionManager(filePath);
        collectionManager.readOutOfFile();
        StudyGroup.setCount(collectionManager.getMaxId());

        var commandManager = new CommandManager() {{
            addNewElement("help", new Help(this));
            addNewElement("exit", new Exit());
            addNewElement("history", new History(this));
            addNewElement("add", new Add(collectionManager));
            addNewElement("show", new Show(collectionManager));
            addNewElement("info", new Info(collectionManager));
            addNewElement("remove_by_id", new Remove(collectionManager));
            addNewElement("remove_lower", new RemoveLower(collectionManager));
            addNewElement("clear", new Clear(collectionManager));
            addNewElement("update", new Update(collectionManager));
            addNewElement("min_by_group_admin", new MinByGroupAdmin(collectionManager));
            addNewElement("print_field_descending_students_count", new PrintFieldDescendingStudentsCount(collectionManager));
            addNewElement("print_descending", new PrintDescending(collectionManager));
            addNewElement("execute_script", new ExecuteScript(collectionManager, this));
            addNewElement("save", new Save(collectionManager));
            addNewElement("add_if_max", new AddIfMax(collectionManager));
        }};

        InfluxDBManager influxDBLoader = new InfluxDBManager(commandManager);
        try (InfluxDBClient client = InfluxDBClient.getInstance(influxDBLoader.getHost(), influxDBLoader.getToken(), "Metrics")) {
            influxDBLoader.queryData(client);
            influxDBLoader.writeiInDB(client);
            new Runner(commandManager).ConsoleMode();
            influxDBLoader.stopFlushing();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}