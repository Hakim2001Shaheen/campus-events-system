import java.util.ArrayList;

/**
 * Keeps the list of events and does the work on it.
 *
 * Nothing in this class reads input or prints, so the console program and the
 * GUI can both use it.
 */
public class EventManager {

    private static final String ROW_FORMAT = "%-6s %-28s %-24s %-18s %8s  %-10s%n";

    private final ArrayList<Event> events = new ArrayList<>();

    /**
     * @return false if another event already has the same ID
     */
    public boolean addEvent(Event event) {
        if (event.getEventId() <= 0 || event.getMaxCapacity() <= 0) {
            throw new IllegalArgumentException("The event has not been filled in.");
        }
        if (searchEventByID(event.getEventId()) != null) {
            return false;
        }
        events.add(event);
        return true;
    }

    /**
     * Linear search through the events.
     *
     * @return the matching event, or null if there is none
     */
    public Event searchEventByID(int targetId) {
        for (Event event : events) {
            if (event.getEventId() == targetId) {
                return event;
            }
        }
        return null;
    }

    /** Builds a table of all events, in the order they were added. */
    public String generateReport() {
        if (events.isEmpty()) {
            return "No events have been entered yet.\n";
        }

        StringBuilder report = new StringBuilder("CAMPUS EVENTS REPORT\n\n");
        report.append(String.format(ROW_FORMAT,
                "ID", "Event Name", "Category", "Venue", "Capacity", "Status"));
        report.append("-".repeat(99)).append("\n");

        for (Event event : events) {
            report.append(String.format(ROW_FORMAT,
                    event.getEventId(), event.getName(), event.getCategory(),
                    event.getVenue(), event.getMaxCapacity(), event.getStatus()));
        }

        report.append("\nTotal events: ").append(events.size()).append("\n");
        return report.toString();
    }
}
