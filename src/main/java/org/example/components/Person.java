package org.example.components;

import org.example.Runner.Runner;

import java.util.Objects;

public class Person extends Component{
    private String name; //Поле не может быть null, Строка не может быть пустой
    private double height; //Значение поля должно быть больше 0
    private Float weight; //Поле может быть null, Значение поля должно быть больше 0
    private String passportID; //Значение этого поля должно быть уникальным, Длина строки не должна быть больше 39, Поле не может быть null
    private Component location; //Поле не может быть null

    private Person(String name, double height, Float weight, String passportID, Component location) {
        super();
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.passportID = passportID;
        this.location = location;
    }

    public static class Builder extends Component.Builder {

        @Override
        public Component build() {
            Component component = new Person(askName(), askHeight(), askWeight(), askPassportId(), askLocation());
            return component;
        }

        public String askName() {
            System.out.print("Введите имя :");
            return Runner.getScanner().nextLine();
        }

        public double askHeight() {
            System.out.print("Введите рост :");
            return Double.parseDouble(Runner.getScanner().nextLine());
        }

        public Float askWeight() {
            System.out.print("Введите вес :");
            return Float.parseFloat(Runner.getScanner().nextLine());

        }

        public String askPassportId() {
            System.out.print("Введите паспортные данные :");
            return Runner.getScanner().nextLine();

        }

        public Component askLocation() {
            return new Location.Builder().build();
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, height, weight, passportID, location);
    }
}
