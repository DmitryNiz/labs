package org.example.commands;

import org.example.managers.CollectionManager;

public class Clear extends Command {
    private CollectionManager groupManager;

    public Clear(CollectionManager groupManager) {
        super("clear", "очистить коллекцию");
        this.groupManager = groupManager;
    }

    @Override
    public void execute(String[] args) {
        groupManager.getComponents().clear();
    }
}
