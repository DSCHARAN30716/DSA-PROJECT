package p2;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BookingSystem system = new BookingSystem();
        Scanner sc = new Scanner(System.in);

        System.out.println("Select Role:");
        System.out.println("1. User");
        System.out.println("2. Admin");
        int role = sc.nextInt();

        if (role == 1) {
            System.out.print("Enter Username: ");
            sc.nextLine();
            User user = new User(sc.nextLine());

            while (true) {
                System.out.println("\n===== TravelFlow System =====");
                System.out.println("1. View Travels");
                System.out.println("2. Sort Travels by Price");
                System.out.println("3. Book Travel (Select Bus → Seat)");
                System.out.println("4. View Booking History");
                System.out.println("5. View Seat Layout");
                System.out.println("6. Cancel Booking");
                System.out.println("7. Search Travel");
                System.out.println("8. View Cheapest Travel");
                System.out.println("9. Booking Queue Status");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                if (choice == 0) {
                    System.out.println("Thank You for Using TravelFlow!");
                    break;
                }

                switch (choice) {
                    case 1 -> system.viewTravels();
                    case 2 -> system.sortByPrice();
                    case 3 -> system.bookTravel(user);
                    case 4 -> system.bookingHistory(user);
                    case 5 -> system.viewSeatLayout();
                    case 6 -> system.cancelBooking();
                    case 7 -> system.searchTravel();
                    case 8 -> system.viewCheapestTravel();
                    case 9 -> system.viewBookingQueue();
                }
            }

        } else {
            Admin admin = new Admin();
            System.out.print("Admin Username: ");
            sc.nextLine();
            String u = sc.nextLine();
            System.out.print("Password: ");
            String p = sc.nextLine();

            if (!admin.login(u, p)) {
                System.out.println("Invalid Admin Credentials");
                sc.close();
                return;
            }

            while (true) {
                System.out.println("\n===== ADMIN PANEL =====");
                System.out.println("1. Undo Last Action");
                System.out.println("2. Booking Analytics");
                System.out.println("3. View Seat Occupancy");
                System.out.println("4. View Waitlist");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                if (choice == 0) break;

                switch (choice) {
                    case 1 -> system.undo();
                    case 2 -> system.analytics();
                    case 3 -> system.viewSeatOccupancy();
                    case 4 -> system.viewWaitlist();
                }
            }
        }
        sc.close();
    }
}