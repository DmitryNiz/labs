package org.example.commands;

public class Command implements Executable {
    private final String name;
    private final String description;

    public Command(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @Override
    public void execute(String[] args) {
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }
}
