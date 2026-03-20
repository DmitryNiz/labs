package org.example.commands;

import org.example.components.StudyGroup;
import org.example.managers.CollectionManager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Команда выводит элементы коллекции в порядке убывания.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class PrintDescending extends CollectionCommand {
    public PrintDescending(CollectionManager collectionManager) {
        super("print_descending", "вывести элементы коллекции в порядке убывания", collectionManager);
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        List<StudyGroup> list = new ArrayList<>(getCollectionManager().getCollection());
        list.sort(Comparator.comparingDouble(StudyGroup::getLength));
        list.forEach(group ->
                System.out.print(group.toString()));
    }
}
