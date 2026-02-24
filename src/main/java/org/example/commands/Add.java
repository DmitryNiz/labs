package org.example.commands;

import org.example.managers.CollectionManager;
import org.example.managers.ComponentManager;

public class Add extends CommandWithArgs {
    public Add(CollectionManager collectionManager, ComponentManager componentManager) {
        super("add", "добавить новый элемент в коллекцию", collectionManager, componentManager);
    }

    @Override
    public void execute(String[] args) {
        getCollectionManager().getComponents().add(getComponentManager().defineBuilder(args[1]).build());
    }
}
