package org.example.managers;

import org.example.components.Component;

import java.util.HashMap;
import java.util.Map;

public class ComponentManager {
    private Map<String, Component.Builder> componentPull = new HashMap<>();

    public void addComponent(String name, Component.Builder component) {
        componentPull.put(name, component);
    }

    public Component.Builder defineBuilder(String pattern) {
        return componentPull.get(pattern);
    }

    public Component.Builder defineBuilder(Component component) {
        return componentPull.get(pattern);
    }
}
