package model;
import exception.InvalidDataException; // Обязательный импорт!

public abstract class GymStaff {
    protected int id;
    protected String name;
    protected double salary;

    public GymStaff(int id, String name, double salary) throws InvalidDataException {
        setId(id);
        setName(name);
        setSalary(salary);
    }

    public void setId(int id) throws InvalidDataException {
        if (id <= 0) throw new InvalidDataException("ID должен быть больше 0!");
        this.id = id;
    }

    public void setName(String name) throws InvalidDataException {
        if (name == null || name.isEmpty()) throw new InvalidDataException("Имя пустое!");
        this.name = name;
    }

    public void setSalary(double salary) throws InvalidDataException {
        if (salary < 0) throw new InvalidDataException("Зарплата не может быть отрицательной!");
        this.salary = salary;
    }

    public String getName() { return name; }
    public abstract void work();

    @Override
    public String toString() {
        return "ID: " + id + " | " + name + " | Зарплата: " + salary;
    }
}