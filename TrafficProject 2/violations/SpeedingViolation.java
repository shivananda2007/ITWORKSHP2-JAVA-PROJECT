package violations;
import models.Person;

public class SpeedingViolation extends Violation {
    private int speedOverLimit;
    public SpeedingViolation(Person person, int speedOverLimit) {
        super(person, "Speeding");
        this.speedOverLimit = speedOverLimit;
    }
    @Override
    public double calculateFine() { return 500 + (speedOverLimit * 50); }
}