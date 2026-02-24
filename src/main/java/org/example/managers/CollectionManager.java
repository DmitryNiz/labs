package org.example.managers;

import org.example.components.Component;
import org.example.exceptions.ThereIsNoIdException;

import java.util.LinkedHashSet;
import java.util.Set;

public class CollectionManager {
    private Set<Component> components = new LinkedHashSet<>();

    public Set<Component> getComponents() {
        return components;
    }

    public Component getElementById(int id) throws ThereIsNoIdException {
        for (Component component : components) {
            if (component.getId() == id) {
                return component;
            }
        }
        throw new ThereIsNoIdException();
    }
}
