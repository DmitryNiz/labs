package org.example.commands;

import org.example.managers.CollectionManager;
import org.example.managers.ComponentManager;

public class RemoveLower extends CommandWithArgs {
    public RemoveLower(CollectionManager collectionManager, ComponentManager componentManager) {
        super("remove_by_id", "удалить элемент из коллекции по его id", collectionManager, componentManager);
    }

    @Override
    public void execute(String[] args) {
        int givenElementHash = getComponentManager().defineBuilder(args[1]).build().hashCode();
        getCollectionManager().getComponents().removeIf(group -> group.hashCode() < givenElementHash);
    }
}