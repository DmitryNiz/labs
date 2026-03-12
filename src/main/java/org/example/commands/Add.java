package org.example.commands;

import org.example.components.StudyGroup;
import org.example.managers.CollectionManager;

/**
 * Команда добавляет новый элемент в коллекцию.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class Add extends CollectionCommand {
    public Add(CollectionManager collectionManager) {
        super("add", "добавить новый элемент в коллекцию", collectionManager);
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        getCollectionManager().getCollection().add(new StudyGroup.Builder(getScanner()).build());
    }
}
