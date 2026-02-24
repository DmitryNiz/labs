package org.example;

import org.example.Runner.Runner;
import org.example.commands.*;
import org.example.components.Person;
import org.example.managers.CollectionManager;
import org.example.managers.CommandManager;
import org.example.managers.ComponentManager;


public class Main {
    public static void main(String[] args) {

        ComponentManager componentManager = new ComponentManager() {{
            addComponent("person", new Person.Builder());
            addComponent("study_group", new Person.Builder());
            addComponent("location", new Person.Builder());
            addComponent("Coordinates", new Person.Builder());
        }};

        CollectionManager collectionManager = new CollectionManager();

        var commandManager = new CommandManager() {{
            addNewElement("help", new Help(this));
            addNewElement("exit", new Exit());
            addNewElement("history", new History(this));
            addNewElement("add", new Add(collectionManager, componentManager));
            addNewElement("show", new Show(collectionManager));
            addNewElement("info", new Info(collectionManager));
            addNewElement("remove_by_id", new Remove(collectionManager, componentManager));
            addNewElement("remove_lower", new RemoveLower(collectionManager, componentManager));
            addNewElement("clear", new Clear(collectionManager));
        }};

        new Runner(commandManager).start();
    }
}
