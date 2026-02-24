package org.example.components;

import org.example.Runner.Runner;

import java.util.Objects;

public class Location extends Component{
    private float x;
    private Float y; //Поле не может быть null
    private String name;//Поле может быть null

    private Location(String name, float x, Float y) {
        super();
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public static class Builder extends Component.Builder {

        @Override
        public Component build() {
            Component component = new Location(askName(), askX(), askY());
            return component;
        }

        @Override
        public void update(Component component){
            if (component instanceof Location location) {
                location.setX(askX());
                location.setY(askY());
                location.setName(askName());
            }
        }

        public String askName() {
            System.out.print("Введите название локации :");
            return Runner.getScanner().nextLine();
        }

        public float askX() {
            System.out.print("Введите X координату :");
            return Float.parseFloat(Runner.getScanner().nextLine());
        }

        public Float askY() {
            System.out.print("Введите Y координату :");
            return Float.parseFloat(Runner.getScanner().nextLine());
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, x, y);
    }

    public void setY(Float y) {
        this.y = y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setName(String name) {
        this.name = name;
    }
}
