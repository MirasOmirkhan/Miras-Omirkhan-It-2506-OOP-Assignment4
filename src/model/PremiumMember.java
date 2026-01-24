package model;
import exception.InvalidGymDataException;

public class PremiumMember extends Member {
    private String personalTrainer;

    public PremiumMember(int id, String name, int age, String personalTrainer) throws InvalidGymDataException {
        super(id, name, age, "Premium");
        this.personalTrainer = personalTrainer;
    }

    @Override
    public void showDetails() {
        System.out.println("[PREMIUM] " + this.toString() + " | Trainer: " + personalTrainer);
    }


    @Override
    public void performWorkout() {
        System.out.println(" Premium client " + name + " trains with a trainer " + personalTrainer);
    }
}
