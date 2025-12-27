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

    public Trainer() {
        this.id = 0;
        this.name = "Unknown";
        this.specialization = "None";
        this.experienceYears = 0;
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    // SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    // METHODS WITH LOGIC
    public boolean isExperienced() {
        return experienceYears >= 5;
    }

    public void addExperience(int years) {
        this.experienceYears += years;
    }

    @Override
    public String toString() {
        return "Trainer{id=" + id +
                ", name='" + name + '\'' +
                ", specialization='" + specialization + '\'' +
                ", experienceYears=" + experienceYears + "}";
    }
}
