public class DrivingTestService extends GovernmentService {

    int age;

    public DrivingTestService(int age) {
        super("Driving Test Service", 10000);
        this.age = age;
    }

    public void isValid() {
        if (age >= 18) {
            System.out.println("You are eligible for driving test");
        } else {
            System.out.println("You are NOT eligible for driving test");
        }
    }

    @Override
    public void howItIsImplemented() {
        System.out.println(
                serviceName +
                        " requires age verification. Fee: " +
                        serviceFee
        );
    }
}
