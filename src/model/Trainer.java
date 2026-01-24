package model;
import exception.InvalidDataException;

public class Trainer extends GymStaff implements Workable {
    private String style;

    public Trainer(int id, String name, double salary, String style) throws InvalidDataException {
        super(id, name, salary);
        this.style = style;
    }

    @Override
    public void work() {
        System.out.println("Тренер " + name + " проводит занятие по " + style);
    }

    @Override
    public void performTask() {
        System.out.println("Проверка тренажеров выполнена тренером.");
    }
}