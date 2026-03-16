package p2;
import java.util.*;

public class BookingSystem {

    ArrayList<Bus> buses = new ArrayList<>();
    LinkedList<Booking> history = new LinkedList<>();
    LinkedList<String> waitlist = new LinkedList<>(); // NEW FEATURE
    Stack<Action> undoStack = new Stack<>();
    Queue<Booking> bookingQueue = new LinkedList<>();
    HashMap<String, Integer> routeCount = new HashMap<>();

    Scanner sc = new Scanner(System.in);
    int bookingId = 100;

    public BookingSystem() {
        buses.add(new Bus("DEL-MUM", 4500));
        buses.add(new Bus("HYD-BLR", 3000));
        buses.add(new Bus("CHN-HYD", 2500));
        buses.add(new Bus("BLR-GOA", 2800));
    }

    // -------- USER FEATURES --------

    void viewTravels() {
        int i = 1;
        System.out.println("\nAvailable Travels:");
        for (Bus b : buses)
            System.out.println(i++ + ". " + b.route + " | ₹" + b.price);
    }

    void sortByPrice() {
        buses.sort(Comparator.comparingInt(b -> b.price));
        System.out.println("Travels sorted by price.");
    }

    Bus chooseBus() {
        viewTravels();
        System.out.print("Choose Bus: ");
        return buses.get(sc.nextInt() - 1);
    }

    void bookTravel(User user) {
        Bus b = chooseBus();
        b.showSeats();

        System.out.print("Select Row: ");
        int r = sc.nextInt();
        System.out.print("Select Column: ");
        int c = sc.nextInt();

        if (b.isSeatFree(r, c)) {
            b.bookSeat(r, c);
            Booking booking = new Booking(++bookingId, user.name, b.route, r, c);
            history.add(booking);
            bookingQueue.add(booking);
            routeCount.put(b.route, routeCount.getOrDefault(b.route, 0) + 1);
            undoStack.push(new Action("BOOK", b, r, c));

            System.out.println("✅ Booking Confirmed! ID: " + booking.id);
        } else {
            waitlist.add(user.name);
            System.out.println("Seat already booked. Added to waitlist.");
        }
    }

    void bookingHistory(User user) {
        for (Booking b : history)
            if (b.user.equals(user.name))
                System.out.println("ID: " + b.id + " | " + b.route +
                        " | Seat(" + b.row + "," + b.col + ")");
    }

    void viewSeatLayout() {
        chooseBus().showSeats();
    }

    void cancelBooking() {
        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();

        Iterator<Booking> it = history.iterator();
        while (it.hasNext()) {
            Booking b = it.next();
            if (b.id == id) {
                for (Bus bus : buses) {
                    if (bus.route.equals(b.route)) {
                        bus.cancelSeat(b.row, b.col);
                        undoStack.push(new Action("CANCEL", bus, b.row, b.col));

                        // WAITLIST HANDLING
                        if (!waitlist.isEmpty()) {
                            String nextUser = waitlist.removeFirst();
                            bus.bookSeat(b.row, b.col);
                            history.add(new Booking(++bookingId, nextUser, b.route, b.row, b.col));
                            System.out.println("Seat reassigned to waitlisted user: " + nextUser);
                        }

                        it.remove();
                        System.out.println("Booking cancelled.");
                        return;
                    }
                }
            }
        }
        System.out.println("Invalid Booking ID");
    }

    void searchTravel() {
        buses.sort(Comparator.comparing(b -> b.route));
        System.out.print("Enter route: ");
        sc.nextLine();
        String key = sc.nextLine();

        int l = 0, r = buses.size() - 1;
        while (l <= r) {
            int m = (l + r) / 2;
            int cmp = buses.get(m).route.compareToIgnoreCase(key);
            if (cmp == 0) {
                Bus b = buses.get(m);
                System.out.println("Found: " + b.route + " | ₹" + b.price);
                return;
            }
            if (cmp < 0) l = m + 1;
            else r = m - 1;
        }
        System.out.println("Route not found.");
    }

    void viewCheapestTravel() {
        Bus b = buses.stream().min(Comparator.comparingInt(x -> x.price)).get();
        System.out.println("Cheapest Travel: " + b.route + " | ₹" + b.price);
    }

    void viewBookingQueue() {
        System.out.println("Pending Booking Requests: " + bookingQueue.size());
    }

    // -------- ADMIN FEATURES --------

    void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        Action a = undoStack.pop();
        if (a.type.equals("BOOK")) a.bus.cancelSeat(a.row, a.col);
        else a.bus.bookSeat(a.row, a.col);
        System.out.println("Undo successful.");
    }

    void analytics() {
        System.out.println("Total Bookings: " + history.size());
        System.out.println("Waitlisted Users: " + waitlist.size());

        Bus cheapest = buses.stream().min(Comparator.comparingInt(b -> b.price)).get();
        System.out.println("Cheapest Route: " + cheapest.route + " | ₹" + cheapest.price);
    }

    void viewSeatOccupancy() {
        for (Bus b : buses) {
            System.out.println("\nRoute: " + b.route);
            b.showSeats();
        }
    }

    void viewWaitlist() {
        System.out.println("Current Waitlist:");
        for (String u : waitlist)
            System.out.println(u);
    }
}