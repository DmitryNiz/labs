package org.example.commands;

import org.example.managers.CollectionManager;
import org.example.managers.ComponentManager;

public class CommandWithArgs extends Command {
    private final CollectionManager collectionManager;
    private final ComponentManager componentManager;

    public CommandWithArgs(String name, String description, CollectionManager groupManager, ComponentManager componentManager) {
        super(name, description);
        this.collectionManager = groupManager;
        this.componentManager = componentManager;
    }

    public CollectionManager getCollectionManager() {
        return collectionManager;
    }

    public ComponentManager getComponentManager() {
        return componentManager;
    }
}
