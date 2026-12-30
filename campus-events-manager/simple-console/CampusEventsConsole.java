import java.util.ArrayList;
import java.util.Scanner;

/**
 * First version of the Campus Events and Workshop Management System.
 *
 * This is written in a procedural way. The data is kept in separate lists and
 * the static methods below do the work on those lists.
 */
public class CampusEventsConsole {

    static final String[] CATEGORIES = {
        "Technical Workshop", "Programming Competition",
        "Professional Training", "Student Development"
    };
    static final String[] STATUSES = {
        "Planned", "Open", "Full", "Completed", "Cancelled"
    };

    static Scanner scanner = new Scanner(System.in);

    // One list per field. The same index in every list is the same event.
    static ArrayList<Integer> eventIds = new ArrayList<>();
    static ArrayList<String> eventNames = new ArrayList<>();
    static ArrayList<String> categories = new ArrayList<>();
    static ArrayList<String> venues = new ArrayList<>();
    static ArrayList<Integer> capacities = new ArrayList<>();
    static ArrayList<String> statuses = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== Campus Events and Workshop Management System ===");

        if (askYesNo("Do you want to start the system? (y/n): ")) {
            run();
        }
        System.out.println("Goodbye.");
    }

    /** Controls the entry and search process until the user wants to stop. */
    static void run() {
        boolean keepGoing = true;

        while (keepGoing) {
            do {
                enterEvent();
            } while (askYesNo("Add another event? (y/n): "));

            do {
                int targetId = readPositiveInt("\nEnter the Event ID to search for: ");
                int index = searchEventByID(targetId);

                if (index == -1) {
                    System.out.println("No event was found with ID " + targetId + ".");
                } else {
                    displayEvent(index);
                }
            } while (askYesNo("Search again? (y/n): "));

            keepGoing = askYesNo("Do you want to enter more events? (y/n): ");
        }
    }

    /** Reads one event from the user and adds each value to its list. */
    static void enterEvent() {
        System.out.println("\n--- New event ---");

        int id = readNewId();
        String name = readText("Event name: ");
        String category = readChoice("Category", CATEGORIES);
        String venue = readText("Venue: ");
        int capacity = readPositiveInt("Maximum capacity: ");
        String status = readChoice("Status", STATUSES);

        // Nothing is stored until every value is valid, so the lists stay in step.
        eventIds.add(id);
        eventNames.add(name);
        categories.add(category);
        venues.add(venue);
        capacities.add(capacity);
        statuses.add(status);

        System.out.println("Event saved.");
    }

    /**
     * Linear search: checks the IDs one at a time, from the start of the list.
     *
     * @return the position of the event, or -1 if the ID is not in the list
     */
    static int searchEventByID(int targetId) {
        for (int i = 0; i < eventIds.size(); i++) {
            if (eventIds.get(i) == targetId) {
                return i;
            }
        }
        return -1;
    }

    static void displayEvent(int index) {
        System.out.println("\nEvent found");
        System.out.println("  Event ID         : " + eventIds.get(index));
        System.out.println("  Event Name       : " + eventNames.get(index));
        System.out.println("  Event Category   : " + categories.get(index));
        System.out.println("  Venue            : " + venues.get(index));
        System.out.println("  Maximum Capacity : " + capacities.get(index));
        System.out.println("  Status           : " + statuses.get(index));
    }

    /** Asks for an ID until the user gives one that is not already used. */
    static int readNewId() {
        while (true) {
            int id = readPositiveInt("Event ID: ");

            if (searchEventByID(id) == -1) {
                return id;
            }
            System.out.println("  That ID is already used. Please enter a different one.");
        }
    }

    static int readPositiveInt(String prompt) {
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

    static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String typed = scanner.nextLine().trim();

            if (!typed.isEmpty()) {
                return typed;
            }
            System.out.println("  This field cannot be empty.");
        }
    }

    /** Shows a numbered menu and returns the option the user picks. */
    static String readChoice(String title, String[] options) {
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

    static boolean askYesNo(String prompt) {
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
