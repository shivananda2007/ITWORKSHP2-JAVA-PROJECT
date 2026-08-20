package violations;
import models.Person;

public class SignalJumpViolation extends Violation {
    public SignalJumpViolation(Person person) {
        super(person, "Signal Jump");
    }

    @Override
    public double calculateFine() {
        return 1000;
    }
}