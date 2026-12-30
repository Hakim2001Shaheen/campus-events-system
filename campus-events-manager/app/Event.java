/**
 * One university event.
 *
 * The fields are private, so the only way to change them is through the
 * setters, and the setters refuse bad values.
 */
public class Event {

    public static final String[] CATEGORIES = {
        "Technical Workshop", "Programming Competition",
        "Professional Training", "Student Development"
    };
    public static final String[] STATUSES = {
        "Planned", "Open", "Full", "Completed", "Cancelled"
    };

    private int eventId;
    private String name;
    private String category;
    private String venue;
    private int maxCapacity;
    private String status;

    /**
     * Default constructor. An ID and capacity of 0 mean "not filled in yet",
     * and EventManager will not store an event in that state.
     */
    public Event() {
        eventId = 0;
        name = "Not set";
        category = "Not set";
        venue = "Not set";
        maxCapacity = 0;
        status = STATUSES[0];
    }

    public Event(int eventId, String name, String category, String venue,
                 int maxCapacity, String status) {
        // Using the setters means the checks are written only once.
        setEventId(eventId);
        setName(name);
        setCategory(category);
        setVenue(venue);
        setMaxCapacity(maxCapacity);
        setStatus(status);
    }

    public int getEventId() {
        return eventId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getVenue() {
        return venue;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public String getStatus() {
        return status;
    }

    public void setEventId(int eventId) {
        if (eventId <= 0) {
            throw new IllegalArgumentException("Event ID must be greater than zero.");
        }
        this.eventId = eventId;
    }

    public void setName(String name) {
        this.name = requireText(name, "Event name");
    }

    public void setCategory(String category) {
        this.category = requireText(category, "Event category");
    }

    public void setVenue(String venue) {
        this.venue = requireText(venue, "Venue");
    }

    public void setMaxCapacity(int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Maximum capacity must be greater than zero.");
        }
        this.maxCapacity = maxCapacity;
    }

    public void setStatus(String status) {
        this.status = requireText(status, "Status");
    }

    /** All the details of this event, one per line. */
    public String getDetails() {
        return "Event ID         : " + eventId + "\n"
             + "Event Name       : " + name + "\n"
             + "Event Category   : " + category + "\n"
             + "Venue            : " + venue + "\n"
             + "Maximum Capacity : " + maxCapacity + "\n"
             + "Status           : " + status;
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }
}
