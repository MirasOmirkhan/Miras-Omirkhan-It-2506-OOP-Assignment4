package model;
import exception.InvalidGymDataException;

public abstract class Member implements Trainable {
    protected int id;
    protected String name;
    protected int age;
    protected String membershipType;

    public Member(int id, String name, int age, String membershipType) throws InvalidGymDataException {
        setId(id);
        setName(name);
        setAge(age);
        this.membershipType = membershipType;
    }


    public void setId(int id) throws InvalidGymDataException {
        if (id <= 0) throw new InvalidGymDataException("ID must be a positive number!");
        this.id = id;
    }

    public void setName(String name) throws InvalidGymDataException {
        if (name == null || name.trim().isEmpty()) throw new InvalidGymDataException("Name cannot be empty!");
        this.name = name;
    }

    public void setAge(int age) throws InvalidGymDataException {
        if (age < 14 || age > 100) throw new InvalidGymDataException("Age must be between 14 and 100 years old!");
        this.age = age;
    }

    public String getName() { return name; }


    public abstract void showDetails();
    public abstract void performWorkout();

    @Override
    public String toString() {
        return String.format("ID: %d | Имя: %-10s | Возраст: %d | Тип: %s", id, name, age, membershipType);
    }
}
