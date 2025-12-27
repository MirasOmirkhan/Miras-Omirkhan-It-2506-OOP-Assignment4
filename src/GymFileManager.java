import java.io.FileWriter;
import java.io.IOException;

public class GymFileManager {

    private String fileName;

    public GymFileManager(String fileName) {
        this.fileName = fileName;
    }

    public void rewriteData(String data) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(data);
        } catch (IOException e) {
            System.out.println("File error");
        }
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public String toString() {
        return "GymFileManager{fileName='" + fileName + "'}";
    }
}