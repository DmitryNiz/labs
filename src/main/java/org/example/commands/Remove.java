package org.example.commands;

import org.example.exceptions.ThereIsNoIdException;
import org.example.managers.CollectionManager;
import org.example.managers.ComponentManager;

public class Remove extends CommandWithArgs {
    public Remove(CollectionManager collectionManager, ComponentManager componentManager) {
        super("remove_by_id", "удалить элемент из коллекции по его id", collectionManager, componentManager);
    }

    @Override
    public void execute(String[] args) {
        try {
            getCollectionManager().getComponents().remove(getCollectionManager().getElementById(Integer.parseInt(args[1])));
        } catch (ThereIsNoIdException e) {
            System.out.println("Нет такого ID");
        } catch (NumberFormatException e) {
            System.out.println("Неправильный тип данных!!");
        }
    }
}
