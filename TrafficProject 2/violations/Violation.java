package violations;
import models.Person;

public abstract class Violation {
    protected Person person;
    protected String violationType;

    public Violation(Person person, String violationType) {
        this.person = person;
        this.violationType = violationType;
    }

    public Person getPerson() { return person; }
    public abstract double calculateFine();

    @Override
    public String toString() {
        return person.toString() + " | Violation: " + violationType + " | Fine: Rs. " + calculateFine();
    }
}