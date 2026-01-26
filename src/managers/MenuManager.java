package managers;


import dao.MemberDAO;
import models.*;
import interfaces.Menu;
import exception.InvalidMemberDataException;
import java.util.Scanner;
import java.util.List; // Added missing import

public class MenuManager implements Menu {
    private MemberDAO dao = new MemberDAO();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void run() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- GYM SYSTEM ---");
            System.out.println("1. Add Member | 2. Show All | 3. Search | 4. Delete | 0. Exit");
            System.out.print("Choice: ");
            if (!sc.hasNextInt()) { sc.next(); continue; }
            choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1: add(); break;
                    case 2: show(); break;
                    case 3: find(); break;
                    case 4: remove(); break;
                    case 0: System.out.println("Bye!"); break;
                }
            } catch (InvalidMemberDataException e) {
                System.out.println("Input Error: " + e.getMessage());
            }
        }
    }

    private void add() throws InvalidMemberDataException {
        System.out.print("Name: "); String n = sc.nextLine();
        System.out.print("Age: "); int a = sc.nextInt();
        System.out.print("Fee: "); double f = sc.nextDouble(); sc.nextLine();
        System.out.print("Trainer: "); String t = sc.nextLine();
        dao.add(n, a, f, t);
    }

    private void show() {
        List<Member> members = dao.getAll();
        for (Member m : members) {
            System.out.println(m);
            m.checkIn();
        }
    }

    private void find() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        List<Member> results = dao.search(name);
        for (Member m : results) System.out.println(m);
    }

    private void remove() {
        System.out.print("Enter ID: ");
        dao.delete(sc.nextInt());
        System.out.println("Deleted.");
    }
}