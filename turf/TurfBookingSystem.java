import java.util.Scanner;

public class TurfBookingSystem {

    private static Scanner sc = new Scanner(System.in);
    private static User loggedInUser = null;
    private static UserService userService = new UserService();
    private static BookingService bookingService = new BookingService();
    private static final String[] LOCATIONS = {
        "Chennai", "Coimbatore", "Bangalore", "Hyderabad"
    };
    private static final String[] TURFS = {
        "GreenTurf", "SuperTurf", "MegaTurf"
    };
    private static final java.util.List<String> ALL_SLOTS = java.util.Arrays.asList(
        "6AM-7AM", "7AM-8AM", "8AM-9AM", "9AM-10AM", "10AM-11AM",
        "11AM-12PM", "12PM-1PM", "1PM-2PM", "2PM-3PM", "3PM-4PM",
        "4PM-5PM", "5PM-6PM", "6PM-7PM", "7PM-8PM", "8PM-9PM"
    );

      public static void main(String[] args) {
        System.out.println("=== Turf Booking System ===");
        if (!DBConnection.testConnection()) {
            System.err.println("Cannot start application: Database connection failed!");
            System.err.println("Please check your MySQL server and database configuration.");
            System.err.println("Run setup_database.sql in MySQL to create the required database and tables.");
            return;
        }
        
        System.out.println("Database connection successful! Starting application...\n");
        
        while (true) {
            System.out.println("\n=== Turf Booking System ===");
            if (loggedInUser == null) {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Choose: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 ->
                        doRegister();
                    case 2 ->
                        doLogin();
                    case 3 -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default ->
                        System.out.println("Invalid choice!");
                }
            } else {
                System.out.println("1. Book Turf");
                System.out.println("2. View My Bookings");
                System.out.println("3. View All Bookings");
                System.out.println("3. Logout");
                System.out.print("Choose: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 ->
                        doBooking();
                    case 2 ->
                        bookingService.viewBookings(loggedInUser.getUserId());
                    case 3 ->
                        bookingService.viewAllBookings();
                    case 4 -> {
                        loggedInUser = null;
                        System.out.println("Logged out.");
                    }
                    default ->
                        System.out.println("Invalid choice!");
                }
            }
        }
    }

    private static void doRegister() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        if (userService.register(username, password, email)) {
            System.out.println("User registered successfully!");
        }
    }

    private static void doLogin() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        User user = userService.login(username, password);
        if (user != null) {
            loggedInUser = user;
            System.out.println("Login successful! Welcome, " + user.getUsername());
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    private static void doBooking() {
        System.out.println("Select Location:");
        for (int i = 0; i < LOCATIONS.length; i++) {
            System.out.println((i + 1) + ". " + LOCATIONS[i]);
        }
        int locChoice = readChoice(1, LOCATIONS.length);
        String location = LOCATIONS[locChoice - 1];

        System.out.println("Select Turf:");
        for (int i = 0; i < TURFS.length; i++) {
            System.out.println((i + 1) + ". " + TURFS[i]);
        }
        int turfChoice = readChoice(1, TURFS.length);
        String turf = TURFS[turfChoice - 1];

        java.util.List<String> available = bookingService.getAvailableSlots(location, turf, ALL_SLOTS);
        if (available.isEmpty()) {
            System.out.println("No slots available for " + turf + " at " + location + ". Try another option.");
            return;
        }

        System.out.println("Available Slots:");
        for (int i = 0; i < available.size(); i++) {
            System.out.println((i + 1) + ". " + available.get(i));
        }
        int slotChoice = readChoice(1, available.size());
        String slot = available.get(slotChoice - 1);

        if (bookingService.bookTurf(loggedInUser.getUserId(), location, turf, slot)) {
            System.out.println("Booking successful!");
        }
    }

    private static int readChoice(int min, int max) {
        int choice;
        while (true) {
            System.out.print("Choose [" + min + "-" + max + "]: ");
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
                if (choice >= min && choice <= max) return choice;
            } else {
                sc.nextLine();
            }
            System.out.println("Invalid choice. Try again.");
        }
    }
}