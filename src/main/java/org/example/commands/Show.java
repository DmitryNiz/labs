package org.example.commands;

import org.example.components.Component;
import org.example.managers.CollectionManager;

public class Show extends Command {

    private CollectionManager groupManager;

    public Show(CollectionManager groupManager) {
        super("show", "вывести в стандартный поток вывода все элементы коллекции в строковом представлении");
        this.groupManager = groupManager;
    }

    @Override
    public void execute(String[] args) {
        for (Component group : groupManager.getComponents()) {
            System.out.print(group.toString());
        }
    }
}
