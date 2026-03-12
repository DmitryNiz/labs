package org.example.commands;

import org.example.managers.CollectionManager;

/**
 * Команда удаляет элемент по его id.
 * Наследуется от CommandWithArgs.
 *
 * @author DmitryNiz
 * @see CommandWithArgs
 */
public class Remove extends CommandWithArgs {
    public Remove(CollectionManager collectionManager) {
        super("remove_by_id", "удалить элемент из коллекции по его id", collectionManager);
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        getCollectionManager().getCollection().remove(getCollectionManager().getElementById(Integer.parseInt(args[1])));
    }
}
