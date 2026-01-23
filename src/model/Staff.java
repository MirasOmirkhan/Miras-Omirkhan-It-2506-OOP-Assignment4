package model;

public abstract class Staff {

    protected int id;
    protected String name;
    protected double salary;

    public Staff(int id, String name, double salary) {
        setId(id);
        setName(name);
        setSalary(salary);
    }

    // abstract methods (REQUIRED)
    public abstract void work();
    public abstract String getRole();

    // setters THROW exceptions (Week 6!)
    public void setId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("ID must be positive");
        this.id = id;
    }

    public void setName(String name) {
        if (name == null || name.trim().length() < 2)
            throw new IllegalArgumentException("Name must be at least 2 characters");
        this.name = name;
    }

    public void setSalary(double salary) {
        if (salary < 0)
            throw new IllegalArgumentException("Salary cannot be negative");
        this.salary = salary;
    }

    @Override
    public String toString() {
        return getRole() + " | ID: " + id + ", Name: " + name + ", Salary: " + salary;
    }
}