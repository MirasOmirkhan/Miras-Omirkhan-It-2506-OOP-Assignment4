package menu;

import model.*;
import exception.InvalidGymDataException;
import java.util.ArrayList;
import java.util.Scanner;

public class GymMenuManager implements Menu {
    private ArrayList<Member> members = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void displayMenu() {
        System.out.println("\n---  GYM ---");
        System.out.println("1. Add Student");
        System.out.println("2. Add a Premium Client");
        System.out.println("3. Show all");
        System.out.println("4. Make all members work");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }

    @Override
    public void run() {
        int choice = -1;
        while (choice != 0) {
            displayMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> addMember(true);
                    case 2 -> addMember(false);
                    case 3 -> viewAll();
                    case 4 -> startWorkouts();
                    case 0 -> System.out.println("Program completed.");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Error: Please enter a numeric value!");
            } catch (Exception e) {
                System.out.println(" An error has occurred: " + e.getMessage());
            }
        }
    }

    private void addMember(boolean isStudent) throws InvalidGymDataException {
        System.out.print("Enter ID: "); int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter name: "); String name = scanner.nextLine();
        System.out.print("Enter age: "); int age = Integer.parseInt(scanner.nextLine());

        if (isStudent) {
            System.out.print("Student number tickets: "); String sId = scanner.nextLine();
            members.add(new StudentMember(id, name, age, sId));
        } else {
            System.out.print("Personal trainer name: "); String trainer = scanner.nextLine();
            members.add(new PremiumMember(id, name, age, trainer));
        }
        System.out.println(" Member added successfully!");
    }

    private void viewAll() {
        System.out.println("\n--- List of all participants ---");
        for (Member m : members) {
            m.showDetails();
        }
    }

    private void startWorkouts() {
        System.out.println("\n--- Training process ---");
        for (Member m : members) {
            m.performWorkout();
        }
    }

}