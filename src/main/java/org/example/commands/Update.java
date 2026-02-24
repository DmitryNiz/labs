package org.example.commands;

import org.example.components.Component;
import org.example.managers.CollectionManager;
import org.example.managers.ComponentManager;

public class Update extends CommandWithArgs{
    public Update(CollectionManager collectionManager, ComponentManager componentManager) {
        super("", "", collectionManager, componentManager);
    }

    @Override
    public void execute(String[] args) {
        int id = Integer.parseInt(args[1]);
        getCollectionManager().getElementById(id);
        getComponentManager().buildNewSample();
    }
}
