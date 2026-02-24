package org.example.commands;

import org.example.managers.CollectionManager;
import org.example.managers.ComponentManager;

public class AddIfMax extends CommandWithArgs {
    public AddIfMax(CollectionManager collectionManager, ComponentManager componentManager) {
        super("add_if_max", "добавить новый элемент в коллекцию", collectionManager, componentManager);
    }
}
