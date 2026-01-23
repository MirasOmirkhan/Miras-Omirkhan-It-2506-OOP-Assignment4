package menu;

import model.*;
import training.*;
import exception.InvalidInputException;

import java.util.ArrayList;
import java.util.Scanner;

public class GymMenu implements Menu {

    private ArrayList<Staff> staffList = new ArrayList<>();
    private ArrayList<TrainingProgram> programs = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public GymMenu() {
        // TEST DATA (как требуют)
        staffList.add(new Trainer(2001, "Murat", 350000, "Strength"));
        staffList.add(new Instructor(3001, "Dana", 250000, 20));
        programs.add(new TrainingProgram("CrossFit", 15000));
    }

    @Override
    public void displayMenu() {
        System.out.println("""
        ===== GYM SYSTEM =====
        1. View All Staff
        2. View Trainers Only
        3. View Instructors Only
        4. Make All Staff Work
        5. View Training Programs
        6. Conduct Training
        0. Exit
        """);
    }

    @Override
    public void run() {
        boolean running = true;

        while (running) {
            displayMenu();
            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> staffList.forEach(System.out::println);
                    case 2 -> staffList.stream()
                            .filter(s -> s instanceof Trainer)
                            .forEach(System.out::println);
                    case 3 -> staffList.stream()
                            .filter(s -> s instanceof Instructor)
                            .forEach(System.out::println);
                    case 4 -> staffList.forEach(Staff::work); // POLYMORPHISM
                    case 5 -> programs.forEach(System.out::println);
                    case 6 -> programs.forEach(TrainingProgram::conduct);
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a number!");
            }
        }
    }
}
