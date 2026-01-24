package model;

import exception.InvalidDataException;

// Наследование от абстрактного класса GymStaff
public class Cleaner extends GymStaff {
    private String cleaningArea; // Уникальное поле: зона уборки (зал, бассейн, раздевалки)

    public Cleaner(int id, String name, double salary, String cleaningArea) throws InvalidDataException {
        // super() вызывает конструктор GymStaff и проверяет ID, имя и зарплату
        super(id, name, salary);
        setCleaningArea(cleaningArea);
    }

    public void setCleaningArea(String cleaningArea) throws InvalidDataException {
        if (cleaningArea == null || cleaningArea.isEmpty()) {
            throw new InvalidDataException("Зона уборки не может быть пустой!");
        }
        this.cleaningArea = cleaningArea;
    }

    // Реализация абстрактного метода родителя
    @Override
    public void work() {
        System.out.println("🧹 Сотрудник клининга " + name + " наводит порядок в зоне: " + cleaningArea);
    }

    @Override
    public String toString() {
        return super.toString() + " | Зона: " + cleaningArea;
    }
}