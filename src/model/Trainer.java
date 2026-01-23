package model;

public class Trainer extends Staff {

    private String specialization;

    public Trainer(int id, String name, double salary, String specialization) {
        super(id, name, salary);
        setSpecialization(specialization);
    }

    @Override
    public void work() {
        System.out.println("Trainer " + name +
                " conducts " + specialization + " training");
    }

    @Override
    public String getRole() {
        return "Trainer";
    }

    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.isEmpty())
            throw new IllegalArgumentException("Specialization cannot be empty");
        this.specialization = specialization;
    }
}
