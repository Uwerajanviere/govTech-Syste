import java.util.HashMap;
import java.util.Map;

public class ManagerClass {

    private Map<String, ServiceApplication> applications;

    public ManagerClass() {
        applications = new HashMap<>();
    }

    public void addApplication(ServiceApplication application) {
        applications.put(application.getAppId(), application);
        System.out.println("Application added successfully");
    }

    public void approve(String id)
            throws ApplicationNotFoundException, InvalidStatusTransitionException {

        if (!applications.containsKey(id)) {
            throw new ApplicationNotFoundException("Application not found: " + id);
        }

        ServiceApplication app = applications.get(id);

        if (app.status == ApplicationStatus.APPROVED) {
            throw new InvalidStatusTransitionException(
                    "Application already approved"
            );
        }

        app.status = ApplicationStatus.APPROVED;
        System.out.println("Application approved");
    }

    public ServiceApplication search(String id)
            throws ApplicationNotFoundException {

        if (!applications.containsKey(id)) {
            throw new ApplicationNotFoundException("Application not found: " + id);
        }

        return applications.get(id);
    }

    public Map<String, ServiceApplication> getApplications() {
        return applications;
    }
}
