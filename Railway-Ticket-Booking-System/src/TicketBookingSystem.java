import java.util.Scanner;

public class TicketBookingSystem {
    public static void main(String[] args) {
        TicketSystem system = new TicketSystem();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n Rail Ticket Booking System");
            System.out.println("1 Book Ticket");
            System.out.println("2 Cancel Ticket");
            System.out.println("3 view Available Tickets");
            System.out.println("4 view Comfirmed Tickets");
            System.out.println("5 view RAC Tickets ");
            System.out.println("6 view Waiting Tickets ");
            System.out.println("7 Exit");
            System.out.println("Enter your choice ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1 :
                    System.out.println("Enter your Name ");
                    String name = sc.nextLine();
                    System.out.println("Enter your age");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter your gender");
                    String gender = sc.nextLine();
                    System.out.println("Enter your berth preference");
                    String preference = sc.nextLine();

                    system.ticketbooking(name,age,gender,preference);
                    break;
                case 2 :
                    System.out.println("Enter your TicketID");
                    String  id = sc.nextLine();
                    system.cancelTicket(id);
                    break;
                case 3:
                    system.AvailableTickets();
                    break;
                case 4:
                    system.printBookedTickets();
                    break;
                case 5:
                    system.viewRACTickets();
                    break;
                case 6:
                    system.viewWAitingTickets();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice ");
                    break;
            }

        }
    }
}
