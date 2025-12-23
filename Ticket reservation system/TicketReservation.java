import java.util.ArrayList;
import java.util.Scanner;

public class TicketReservation {
    public static void main(String[] args) {

        ArrayList<Ticket> tickets = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Ticket Reservation System ---");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Ticket ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Passenger Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Source: ");
                    String source = sc.nextLine();

                    System.out.print("Enter Destination: ");
                    String dest = sc.nextLine();

                    System.out.print("Enter compartment(AC/Normal): ");
                    String compartment = sc.nextLine();

                    tickets.add(new Ticket(id, name, source, dest, compartment));
                    System.out.println("✅ Ticket Booked Successfully");
                    break;

                case 2:
                    if (tickets.isEmpty()) {
                        System.out.println("No tickets booked.");
                    } else {
                        for (Ticket t : tickets) {
                            System.out.println(
                                "ID: " + t.ticketId +
                                ", Name: " + t.passengerName +
                                ", From: " + t.source +
                                ", To: " + t.destination +
                                ", Compartment: " + t.compartment
                            );
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Ticket ID to cancel: ");
                    int cancelId = sc.nextInt();
                    boolean found = false;

                    for (Ticket t : tickets) {
                        if (t.ticketId == cancelId) {
                            tickets.remove(t);
                            System.out.println("❌ Ticket Cancelled");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Ticket not found.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);
    }
}