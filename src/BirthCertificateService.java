public class BirthCertificateService extends GovernmentService {

    int age;
    String parentName;
    String location;
    String yourName;

    public BirthCertificateService(
            int age,
            String parentName,
            String location,
            String yourName
    ) {
        super("Birth Certificate Service", 5000);
        this.age = age;
        this.parentName = parentName;
        this.location = location;
        this.yourName = yourName;
    }

    public void display() {
        System.out.println(
                "Your name is " + yourName +
                        ", parent is " + parentName +
                        ", born in " + location +
                        ", age " + age
        );
    }

    @Override
    public void howItIsImplemented() {
        System.out.println(
                serviceName +
                        " is processed based on place of birth: " +
                        location +
                        ". Fee: " + serviceFee
        );
    }
}
