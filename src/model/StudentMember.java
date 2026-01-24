package model;
import exception.InvalidGymDataException;

public class StudentMember extends Member {
    private String studentId;

    public StudentMember(int id, String name, int age, String studentId) throws InvalidGymDataException {
        super(id, name, age, "Student"); // Вызов конструктора родителя (W4)
        this.studentId = studentId;
    }

    @Override
    public void showDetails() {
        System.out.println("[STUDENT] " + this.toString() + " | Student Ticket: " + studentId);
    }

    @Override
    public void performWorkout() {
        System.out.println(" Student " + name + " doing a cardio workout.");
    }

    // Уникальный метод для демонстрации приведения типов
    public void applyDiscount() {
        System.out.println(" Student discount " + name + " applied.");
    }
}