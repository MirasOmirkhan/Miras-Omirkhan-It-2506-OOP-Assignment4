package menu;

import model.*; // Импорт всех классов из model
import exception.InvalidDataException; // Импорт ошибки
import java.util.ArrayList;
import java.util.Scanner;

public class GymMenu implements Menu {
    private ArrayList<GymStaff> list = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void run() {
        while (true) {
            System.out.println("\n1. Добавить тренера\n2. Показать всех\n0. Выход");
            try {
                int choice = Integer.parseInt(sc.nextLine()); // Читаем как строку, чтобы не было ошибок
                if (choice == 0) break;
                if (choice == 1) addTrainer();
                if (choice == 2) showAll();
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void addTrainer() throws InvalidDataException {
        System.out.print("ID: "); int id = Integer.parseInt(sc.nextLine());
        System.out.print("Имя: "); String name = sc.nextLine();
        System.out.print("Зарплата: "); double sal = Double.parseDouble(sc.nextLine());
        System.out.print("Стиль: "); String style = sc.nextLine();
        list.add(new Trainer(id, name, sal, style));
        System.out.println("Добавлен!");
    }

    private void showAll() {
        for (GymStaff s : list) {
            System.out.println(s);
            s.work();
        }
    }
}
