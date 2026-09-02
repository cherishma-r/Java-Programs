import java.util.Scanner;

public class trafficviolationanalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle number: ");
        String vehicleNumber = sc.nextLine();

        System.out.print("Enter vehicle speed: ");
        int speed = sc.nextInt();

        System.out.print("Enter speed limit: ");
        int speedLimit = sc.nextInt();

        System.out.print("Enter driver age: ");
        int age = sc.nextInt();

        System.out.print("Is helmet worn? (true/false): ");
        boolean helmet = sc.nextBoolean();

        System.out.print("Is seatbelt worn? (true/false): ");
        boolean seatbelt = sc.nextBoolean();

        System.out.print("Does driver have a valid license? (true/false): ");
        boolean license = sc.nextBoolean();

        System.out.print("Is it an emergency vehicle? (true/false): ");
        boolean emergency = sc.nextBoolean();

        int fine = 0;
        int violations = 0;

        System.out.println("\n----- TRAFFIC VIOLATION REPORT -----");
        System.out.println("Vehicle Number: " + vehicleNumber);

        if (speed > speedLimit && !emergency) {
            System.out.println("Violation: Overspeeding - Fine: Rs.1000");
            fine += 1000;
            violations++;
        }

        if (!helmet) {
            System.out.println("Violation: No Helmet - Fine: Rs.500");
            fine += 500;
            violations++;
        }

        if (!seatbelt) {
            System.out.println("Violation: No Seatbelt - Fine: Rs.500");
            fine += 500;
            violations++;
        }

        if (!license) {
            System.out.println("Violation: No Valid License - Fine: Rs.2000");
            fine += 2000;
            violations++;
        }

        if (age < 18) {
            System.out.println("Violation: Driver Below Legal Age");
            violations++;
        }

        if (violations == 0) {
            System.out.println("No Traffic Violations");
        } else {
            System.out.println("Total Violations: " + violations);
            System.out.println("Total Fine: Rs." + fine);
        }

        sc.close();
    }
}