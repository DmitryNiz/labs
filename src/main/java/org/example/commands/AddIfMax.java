package org.example.commands;

import org.example.components.StudyGroup;
import org.example.managers.CollectionManager;

import java.util.Comparator;
import java.util.Optional;

/**
 * Команда добавляет новый элемент в коллекцию если его Hash больше чем у остальных ее элементов.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class AddIfMax extends CollectionCommand {
    public AddIfMax(CollectionManager collectionManager) {
        super("add_if_max", "добавить новый элемент в коллекцию", collectionManager);
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        StudyGroup studyGroup = new StudyGroup.Builder(getScanner()).build();
        int givenElementHash = studyGroup.hashCode();
        Optional<StudyGroup> maxStudyGroup = getCollectionManager().getCollection().stream().max(Comparator.comparing(collection -> collection.hashCode()));
        if (maxStudyGroup.hashCode() < givenElementHash) {
            getCollectionManager().getCollection().add(studyGroup);
        }
    }
}
