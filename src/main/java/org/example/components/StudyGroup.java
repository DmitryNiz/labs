package org.example.components;

import org.example.Runner.Runner;

import java.time.LocalDateTime;
import java.util.Objects;

public class StudyGroup extends Component{
    private String name; //Поле не может быть null, Строка не может быть пустой
    private Component coordinates; //Поле не может быть null
    private java.time.LocalDateTime creationDate; //Поле не может быть null, Значение этого поля должно генерироваться автоматически
    private int studentsCount; //Значение поля должно быть больше 0
    private Double averageMark; //Значение поля должно быть больше 0, Поле может быть null
    private FormOfEducation formOfEducation; //Поле не может быть null
    private Semester semesterEnum; //Поле не может быть null
    private Person groupAdmin; //Поле может быть null

    private StudyGroup(String name, Component coordinates) {
        super();
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = LocalDateTime.now();
    }

    public static class Builder extends Component.Builder {

        public Component build() {
            Component component = new StudyGroup(askName(), askCoordinates());
            return component;
        }

        public String askName() {
            System.out.print("Введите имя :");
            return Runner.getScanner().nextLine();
        }

        public Component askCoordinates() {
            return new Coordinates.Builder().build();
        }
    }

    @Override
    public String toString() {
        return "ID : " + getId() + "\n" +
                "name : " + name + "\n" +
                "Coordinates : " + coordinates.toString() + "\n" +
                "Creation date : " + creationDate + "\n";
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), name, coordinates, creationDate);
    }
}
