import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

public class RevenueReport {

    public void generate(Map<String, ServiceApplication> applications) {

        double totalRevenue = 0;

        try (PrintWriter pw =
                     new PrintWriter(new FileWriter("revenueReport.txt"))) {

            pw.println("Revenue Report ");

            for (ServiceApplication app : applications.values()) {

                if (app.status == ApplicationStatus.APPROVED) {
                    double fee = app.getGovernmentService().getServiceFee();
                    totalRevenue += fee;

                    pw.println(
                            app.getGovernmentService().getServiceName() +
                                    " -> " + fee
                    );
                }
            }

            pw.println("---------");
            pw.println("Total Revenue: " + totalRevenue);

            System.out.println("Revenue report generated");

        } catch (IOException e) {
            System.out.println("Error generating revenue report");
        }
    }
}
