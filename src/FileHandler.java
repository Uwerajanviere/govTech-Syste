import java.io.*;
import java.util.Map;

public class FileHandler {

    private static final String FILE_NAME = "applications.txt";


    public void save(Map<String, ServiceApplication> applications) {

        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (ServiceApplication app : applications.values()) {

                pw.println(
                        app.getAppId() + "," +
                                app.status + "," +
                                app.getGovernmentService().getServiceName() + "," +
                                app.getGovernmentService().getServiceFee()
                );
            }

            System.out.println("Applications saved to file");

        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }


    public void load() {

        try (BufferedReader br =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error loading file");
        }
    }
}
