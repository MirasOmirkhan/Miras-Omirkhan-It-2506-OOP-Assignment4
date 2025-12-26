import java.io.FileWriter;
import java.io.IOException;

public class GymFileManager {

    public static void saveMemberToFile(Member member) {
        try (FileWriter writer = new FileWriter("members.txt", true)) {
            writer.write(member.toString() + "\n");
        } catch (IOException e) {
            System.out.println("Ошибка записи в файл");
        }
    }

    public static void saveTrainerToFile(Trainer trainer) {
        try (FileWriter writer = new FileWriter("trainers.txt", true)) {
            writer.write(trainer.toString() + "\n");
        } catch (IOException e) {
            System.out.println("Ошибка записи в файл");
        }
    }
}