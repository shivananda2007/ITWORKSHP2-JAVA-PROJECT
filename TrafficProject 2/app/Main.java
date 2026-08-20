package app;
import java.util.Scanner;
import models.Person;
import violations.*;
import service.TrafficService;

public class Main {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TrafficService service = new TrafficService();

        while (true) {
            try {
                System.out.println("\n======================================");
                System.out.println("   TRAFFIC VIOLATION TRACKER SYSTEM");
                System.out.println("======================================");
                System.out.println("1. Add Speeding Violation");
                System.out.println("2. Add Signal Jump Violation");
                System.out.println("3. Display All Violations");
                System.out.println("4. Calculate Total Fine by License");
                System.out.println("5. Display Total Collected Fine");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        Person p1 = readPerson(sc);
                        System.out.print("Enter Speed over limit (km/h): ");
                        int speed = Integer.parseInt(sc.nextLine());
                        service.addViolation(new SpeedingViolation(p1, speed));
                        break;
                    case 2:
                        Person p2 = readPerson(sc);
                        service.addViolation(new SignalJumpViolation(p2));
                        break;
                    case 3:
                        service.displayAll();
                        break;
                    case 4:
                        System.out.print("Enter License Number: ");
                        String license = sc.nextLine().trim();
                        System.out.println("Total Fine: Rs. " + service.calculateTotalFineByLicense(license));
                        break;
                    case 5:
                        System.out.println("Total Fine Collected: Rs. " + service.calculateOverallCollectedFine());
                        break;
                    case 6:
                        System.out.println("Exiting...");
                        sc.close();
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // You also need the readPerson helper method here!
    private static Person readPerson(Scanner sc) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter License Number: ");
        String license = sc.nextLine().trim();
        System.out.print("Enter Vehicle Number: ");
        String vehicle = sc.nextLine().trim();
        return new Person(name, license, vehicle);
    }
}