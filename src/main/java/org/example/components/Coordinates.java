package org.example.components;

import org.example.Runner.Runner;

import java.util.Objects;

public class Coordinates extends Component{
    private Float x; //Значение поля должно быть больше -893, Поле не может быть null
    private int y;

    public Coordinates(Float x, int y) {
        super();
        this.x = x;
        this.y = y;
    }

    public static class Builder extends Component.Builder {

        @Override
        public Component build() {
            Component component = new Coordinates(askX(), askY());
            return component;
        }

        @Override
        public void update(Component component) {
            if (component instanceof Coordinates coordinates) {
                coordinates.setX(askX());
                coordinates.setY(askY());
            }
        }

        public Float askX() {
            System.out.print("Введите X координату :");
            return Float.parseFloat(Runner.getScanner().nextLine());
        }

        public int askY() {
            System.out.print("Введите Y координату :");
            return Integer.parseInt(Runner.getScanner().nextLine());
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    public void setX(Float x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
