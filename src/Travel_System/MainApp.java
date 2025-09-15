package Travel_System;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Enter passenger name:");
            String name = sc.nextLine();

            System.out.println("Enter passenger age:");
            int age = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            Passenger p = new Passenger(name, age);

            System.out.println("Enter Your Choice (metro, train, bus): ");
            String choice = sc.nextLine().toLowerCase();

            Transport t = null;

            // Create correct object using switch
            switch (choice) {
                case "metro": t = new Transport.Metro(); break;
                case "train": t = new Transport.Train(); break;
                case "bus":   t = new Transport.Bus();   break;
                default:
                    System.out.println("Invalid choice, defaulting to Bus.");
                    t = new Transport.Bus();
            }

            System.out.println("Enter your distance (Km): ");
            int KMeter = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            double fare = t.ticketFare(KMeter);

            t.displayTransport();
            System.out.println("Passenger Name: " + p.getName());
            System.out.println("Passenger Age: " + p.getAge());
            System.out.println("Passenger Ticket ID: " + p.getTicketId());
            System.out.println("Passenger Distance (Km): " + KMeter);
            System.out.println("Passenger Fare: Rs. " + fare);

            // Option to exit the loop
            System.out.println("\nDo you want to book another ticket? (yes/no): ");
            String again = sc.nextLine().toLowerCase();
            if (!again.equals("yes")) {
                System.out.println("Thank you for using Travel System!");
                break;
            }
        }

        sc.close();
    }
}
