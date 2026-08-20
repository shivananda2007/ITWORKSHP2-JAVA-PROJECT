package service;
import violations.Violation;


public class TrafficService {

    private Violation[] violations = new Violation[100];
    private int count = 0;

    public void addViolation(Violation violation) {
        if (count < violations.length) {
            violations[count++] = violation;
            System.out.println("\nViolation recorded successfully!");
        } else {
            System.out.println("Storage full!");
        }
    }

    public void displayAll() {
        if (count == 0) {
            System.out.println("No violations recorded.");
            return;
        }
        System.out.println("\n========== ALL VIOLATIONS ==========");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + violations[i]);
        }
    }

    public double calculateTotalFineByLicense(String licenseNumber) {
        double total = 0;
        for (int i = 0; i < count; i++) {
            if (violations[i].getPerson().getLicenseNumber().equalsIgnoreCase(licenseNumber)) {
                total += violations[i].calculateFine();
            }
        }
        return total;
    }

    public double calculateOverallCollectedFine() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += violations[i].calculateFine();
        }
        return sum;
    }
    
    public boolean licenseExists(String licenseNumber) {
        for (int i = 0; i < count; i++) {
            if (violations[i].getPerson().getLicenseNumber().equalsIgnoreCase(licenseNumber)) {
                return true;
            }
        }
        return false;
    }
}