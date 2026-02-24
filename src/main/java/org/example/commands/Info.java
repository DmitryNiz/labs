package org.example.commands;

import org.example.managers.CollectionManager;

public class Info extends Command {
    private CollectionManager groupManager;

    public Info(CollectionManager groupManager) {
        super("info", "вывести в стандартный поток вывода информацию о коллекции (тип, дата инициализации, количество элементов и т.д.)");
        this.groupManager = groupManager;
    }

    @Override
    public void execute(String[] args) {
        System.out.println("=== Информация о коллекции ===");
        System.out.println("Имя коллекции: " + "Groups");
        System.out.println("Тип коллекции: " + groupManager.getClass().getSimpleName());
        System.out.println("Размер: " + groupManager.getComponents().size());
    }
}
