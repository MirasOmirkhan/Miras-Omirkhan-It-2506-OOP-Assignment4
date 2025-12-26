public class Main {
    public static void main(String[] args) {

        System.out.println("=== GYM MANAGEMENT SYSTEM ===\n");

        Member m1 = new Member(1, "Alex", 22, "Standard");
        Member m2 = new Member(2, "Maria", 17, "Basic");

        Trainer t1 = new Trainer(101, "John", "Fitness", 6);

        System.out.println("Members:");
        System.out.println(m1);
        System.out.println(m2);

        System.out.println("\nTrainer:");
        System.out.println(t1);

        System.out.println("\nTesting methods:");
        System.out.println("Alex adult: " + m1.isAdult());
        System.out.println("Maria adult: " + m2.isAdult());
        System.out.println("Trainer experienced: " + t1.isExperienced());

        m1.upgradeMembership("Premium");
        System.out.println("Alex new membership: " + m1.getMembershipType());

        GymFileManager.saveMemberToFile(m1);
        GymFileManager.saveMemberToFile(m2);
        GymFileManager.saveTrainerToFile(t1);

        System.out.println("\nData saved to files.");
        System.out.println("=== PROGRAM COMPLETE ===");
    }
}