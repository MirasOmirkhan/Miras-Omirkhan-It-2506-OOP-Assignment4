public class Main {
    public static void main(String[] args) {

        System.out.println("=== GYM MANAGEMENT SYSTEM ===\n");

        Member m1 = new Member(1, "Alex", 22, "Standard");
        Member m2 = new Member();

        Trainer t1 = new Trainer(101, "John", "Fitness", 6);

        GymFileManager fileManager = new GymFileManager("members.txt");

        // PRINT OBJECTS
        System.out.println(m1);
        System.out.println(m2);
        System.out.println(t1);
        System.out.println(fileManager);

        // TEST GETTERS
        System.out.println("\nAge: " + m1.getAge());
        System.out.println("Trainer experience: " + t1.getExperienceYears());

        // TEST SETTERS
        m2.setName("Maria");
        m2.setAge(17);
        m2.setMembershipType("Basic");

        // TEST METHODS
        System.out.println("\nMaria adult: " + m2.isAdult());
        m1.upgradeMembership("Premium");
        t1.addExperience(2);

        // FILE WRITE
        fileManager.rewriteData(m1.toString() + "\n" + m2.toString());


    }
}