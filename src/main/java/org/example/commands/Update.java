package org.example.commands;

import org.example.components.StudyGroup;
import org.example.managers.CollectionManager;

/**
 * Команда обновляет значение элемента коллекции по его id.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CommandWithArgs
 */
public class Update extends CommandWithArgs {
    public Update(CollectionManager collectionManager) {
        super("update", "обновить значение элемента коллекции, id которого равен заданному", collectionManager);
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        new StudyGroup.Builder(getScanner()).update(getCollectionManager().getElementById(Integer.parseInt(args[1])));
    }
}
