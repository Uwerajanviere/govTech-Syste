public abstract class GovernmentService {

    protected String serviceName;
    protected double serviceFee;

    public GovernmentService(String serviceName, double serviceFee) {
        this.serviceName = serviceName;
        this.serviceFee = serviceFee;
    }

    public double getServiceFee() {
        return serviceFee;
    }

    public String getServiceName() {
        return serviceName;
    }

    public abstract void howItIsImplemented();
}
