package org.example.commands;

import org.example.managers.CollectionManager;

/**
 * Команда сохраняет коллекцию в заданный .json файл.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class Save extends CollectionCommand {
    public Save(CollectionManager collectionManager) {
        super("save", "сохранить коллекцию в файл", collectionManager);
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        getCollectionManager().writeInFile();
    }
}
