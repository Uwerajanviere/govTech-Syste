public class ServiceApplication {

    private String appId;
    private Citizen citizen;
    private GovernmentService governmentService;
    ApplicationStatus status;

    public ServiceApplication(
            String appId,
            Citizen citizen,
            GovernmentService governmentService,
            ApplicationStatus status
    ) {
        this.appId = appId;
        this.citizen = citizen;
        this.governmentService = governmentService;
        this.status = status;
    }

    public String getAppId() {
        return appId;
    }

    public GovernmentService getGovernmentService() {
        return governmentService;
    }

    @Override
    public String toString() {
        return "Application ID: " + appId +
                ", Citizen: " + citizen.getName() +
                ", Service: " + governmentService.getServiceName() +
                ", Status: " + status;
    }
}
