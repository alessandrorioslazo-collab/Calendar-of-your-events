/**
 * CalendarEvent represents one simple event in the calendar.
 *
 * This class is intentionally simple for HW#1.
 * In HW#2, students may refactor or extend this idea using inheritance
 * and polymorphism.
 */
public class CalendarEvent {
    private String title;
    private CalendarDate date;
    private String startTime;
    private int durationMinutes;
    private String owner;
    private String location;

    /**
     * Constructs a CalendarEvent object.
     *
     * @param title event title
     * @param date event date
     * @param startTime start time, such as "09:30 am"
     * @param durationMinutes duration in minutes
     * @param owner event owner
     * @param location event location
     */
    public CalendarEvent(String title, CalendarDate date, String startTime,
                         int durationMinutes, String owner, String location) {
        // TODO: Validate parameters before assigning, if needed.
        this.title = title;
        this.date = date;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
        this.owner = owner;
        this.location = location;
    }

    public String getTitle() {
        return title;
    }

    public CalendarDate getDate() {
        return date;
    }

    public String getStartTime() {
        return startTime;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getOwner() {
        return owner;
    }

    public String getLocation() {
        return location;
    }

    public void setTitle(String title) {
        // TODO: Validate non-empty title.
        this.title = title;
    }

    public void setDate(CalendarDate date) {
        // TODO: Validate non-null and valid date.
        this.date = date;
    }

    public void setStartTime(String startTime) {
        // TODO: Validate start-time format.
        this.startTime = startTime;
    }

    public void setDurationMinutes(int durationMinutes) {
        // TODO: Validate positive duration.
        this.durationMinutes = durationMinutes;
    }

    public void setOwner(String owner) {
        // TODO: Validate non-empty owner.
        this.owner = owner;
    }

    public void setLocation(String location) {
        // TODO: Validate non-empty location.
        this.location = location;
    }

    /**
     * Checks whether this event occurs on the given date.
     *
     * @param otherDate date to compare against
     * @return true if the event date matches otherDate; false otherwise
     */
    public boolean occursOn(CalendarDate otherDate) {
        // TODO: Compare month, day, and year.
        return false;
    }

    /**
     * Checks whether this event is owned by the given owner.
     * The comparison should be case-insensitive.
     *
     * @param ownerName owner name to search for
     * @return true if owner matches; false otherwise
     */
    public boolean isOwnedBy(String ownerName) {
        // TODO: Implement case-insensitive owner comparison.
        return false;
    }

    /**
     * Returns the event in the required comma-separated format:
     *
     * EVENT, title, date, startTime, durationMinutes, owner, location
     *
     * @return formatted event string
     */
    public String toString() {
        // TODO: Return event in the required format.
        return "EVENT, " + title + ", " + date + ", " + startTime + ", "
                + durationMinutes + ", " + owner + ", " + location;
    }
}
