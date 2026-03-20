package org.example.commands;

import org.example.components.StudyGroup;
import org.example.managers.CollectionManager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Команда выводит значения поля studentsCount всех элементов в порядке убывания.
 * Наследуется от CollectionCommand.
 *
 * @author DmitryNiz
 * @see CollectionCommand
 */
public class PrintFieldDescendingStudentsCount extends CollectionCommand {

    public PrintFieldDescendingStudentsCount(CollectionManager collectionManager) {
        super("print_field_descending_students_count", "вывести значения поля studentsCount всех элементов в порядке убывания", collectionManager);
    }

    /**
     * Метод исполнения команды.
     *
     * @param args параметры исполнения (там где нужны).
     */
    @Override
    public void execute(String[] args) {
        List<StudyGroup> list = new ArrayList<>(getCollectionManager().getCollection());
        list.sort(Comparator.comparingInt(StudyGroup::getStudentsCount));
        list.forEach(group ->
                System.out.println(group.getStudentsCount()));
    }
}
