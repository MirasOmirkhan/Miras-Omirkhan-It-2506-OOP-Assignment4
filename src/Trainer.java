public class Trainer {
    private int id;
    private String name;
    private String specialization;
    private int experienceYears;

    public Trainer(int id, String name, String specialization, int experienceYears) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
    }

    public boolean isExperienced() {
        return experienceYears >= 5;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + specialization + "," + experienceYears;
    }
}