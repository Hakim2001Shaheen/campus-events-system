import java.util.Scanner;

/**
 * Console program that uses Event objects and an EventManager.
 * This class only talks to the user. The rules are in Event and EventManager.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EventManager manager = new EventManager();

    public static void main(String[] args) {
        System.out.println("=== Campus Events and Workshop Management System ===");

        if (askYesNo("Do you want to start the system? (y/n): ")) {
            run();
        }
        System.out.println("Goodbye.");
    }

    private static void run() {
        boolean keepGoing = true;

        while (keepGoing) {
            do {
                enterEvent();
            } while (askYesNo("Add another event? (y/n): "));

            do {
                searchForEvent();
            } while (askYesNo("Search again? (y/n): "));

            System.out.println("\n" + manager.generateReport());
            keepGoing = askYesNo("Do you want to enter more events? (y/n): ");
        }
    }

    private static void enterEvent() {
        System.out.println("\n--- New event ---");

        int id = readNewId();
        String name = readText("Event name: ");
        String category = readChoice("Category", Event.CATEGORIES);
        String venue = readText("Venue: ");
        int capacity = readPositiveInt("Maximum capacity: ");
        String status = readChoice("Status", Event.STATUSES);

        manager.addEvent(new Event(id, name, category, venue, capacity, status));
        System.out.println("Event saved.");
    }

    private static void searchForEvent() {
        int targetId = readPositiveInt("\nEnter the Event ID to search for: ");
        Event found = manager.searchEventByID(targetId);

        if (found == null) {
            System.out.println("No event was found with ID " + targetId + ".");
        } else {
            System.out.println("\nEvent found\n" + found.getDetails());
        }
    }

    private static int readNewId() {
        while (true) {
            int id = readPositiveInt("Event ID: ");

            if (manager.searchEventByID(id) == null) {
                return id;
            }
            System.out.println("  That ID is already used. Please enter a different one.");
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String typed = scanner.nextLine().trim();

            try {
                int number = Integer.parseInt(typed);
                if (number > 0) {
                    return number;
                }
                System.out.println("  The number must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a whole number (digits only, up to "
                        + Integer.MAX_VALUE + ").");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String typed = scanner.nextLine().trim();

            if (!typed.isEmpty()) {
                return typed;
            }
            System.out.println("  This field cannot be empty.");
        }
    }

    private static String readChoice(String title, String[] options) {
        System.out.println(title + " options:");
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i]);
        }

        while (true) {
            int choice = readPositiveInt(title + " number: ");
            if (choice <= options.length) {
                return options[choice - 1];
            }
            System.out.println("  Please choose a number from 1 to " + options.length + ".");
        }
    }

    private static boolean askYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("  Please answer y or n.");
        }
    }
}
