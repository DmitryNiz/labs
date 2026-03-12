package org.example.commands;

import org.example.components.Component;
import org.example.managers.CollectionManager;

/**
 * Команда выводит строковое представление всех элементов коллекции.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class Show extends CollectionCommand {

    public Show(CollectionManager collectionManager) {
        super("show", "вывести в стандартный поток вывода все элементы коллекции в строковом представлении", collectionManager);
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        if (!getCollectionManager().getCollection().isEmpty()) {
            for (Component group : getCollectionManager().getCollection()) {
                System.out.print(group.toString());
            }
        } else {
            System.out.println("Коллекция пуста!");
        }
    }
}
