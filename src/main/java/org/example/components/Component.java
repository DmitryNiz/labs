package org.example.components;

public class Component {
    private int id;
    static int count = 1;

    public Component(){
        this.id = count;
        count++;
    }

    public int getId() {
        return id;
    }

    public abstract static class Builder {
        public abstract Component build();
        public abstract void update(Component component);
    }
}
