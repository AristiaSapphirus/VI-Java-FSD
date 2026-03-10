import java.io.FileWriter;
import java.io.IOException;

public class AppendToFile {
    public static void main(String[] args) {
        String fileName = "example.txt";
        String textToAppend = "This is appended text.\n";

        try (FileWriter fw = new FileWriter(fileName, true)) {
            fw.write(textToAppend);
            System.out.println("Text appended successfully!");
        } catch (IOException e) {
            System.err.println("Error while appending: " + e.getMessage());
        }
    }
}
