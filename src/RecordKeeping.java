import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class RecordKeeping {

    public void readRecords() {
        try (BufferedReader bf =
                     new BufferedReader(new FileReader("applicationRecords.txt"))) {

            String line;
            while ((line = bf.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}
