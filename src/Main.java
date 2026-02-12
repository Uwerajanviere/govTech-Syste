import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ManagerClass manager = new ManagerClass();
        FileHandler fileHandler = new FileHandler();
        RevenueReport report = new RevenueReport();

        System.out.println("=== Digital Government Service System ===");

        System.out.print("Enter citizen ID: ");
        int citizenId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter citizen name: ");
        String citizenName = scanner.nextLine();

        System.out.print("Enter citizen email: ");
        String citizenEmail = scanner.nextLine();

        Citizen citizen =
                new Citizen(citizenId, citizenName, citizenEmail);


        System.out.println("\nChoose Service:");
        System.out.println("1. Birth Certificate Service");
        System.out.println("2. Driving Test Service");
        System.out.print("Enter choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        GovernmentService service = null;

        if (choice == 1) {
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter parent name: ");
            String parentName = scanner.nextLine();

            System.out.print("Enter place of birth: ");
            String location = scanner.nextLine();

            service = new BirthCertificateService(
                    age,
                    parentName,
                    location,
                    citizenName
            );

        } else if (choice == 2) {
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            service = new DrivingTestService(age);

        } else {
            System.out.println("Invalid service choice");
            return;
        }

        System.out.print("\nEnter Application ID: ");
        String appId = scanner.nextLine();

        ServiceApplication application =
                new ServiceApplication(
                        appId,
                        citizen,
                        service,
                        ApplicationStatus.PENDING
                );

        manager.addApplication(application);

        System.out.println("\nDo you want to approve this application?");
        System.out.print("Enter yes or no: ");
        String approveChoice = scanner.nextLine();

        if (approveChoice.equalsIgnoreCase("yes")) {
            try {
                manager.approve(appId);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        fileHandler.save(manager.getApplications());
        report.generate(manager.getApplications());

        System.out.println("\nThank you for using the system!");

        scanner.close();
    }
}
