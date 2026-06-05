public class CalendarEvent {

    private String title;
    private CalendarDate date;
    private String startTime;
    private int durationMinutes;
    private String owner;
    private String location;


    //Constructor
    public CalendarEvent(String title, CalendarDate date, String startTime,
                         int durationMinutes, String owner, String location) {

        this.title = title;
        this.date = date;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
        this.owner = owner;
        this.location = location;
    }

    //getters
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


    //setters
    public void setTitle(String title) {
        //title can't be empty
        if (title != null && !title.isEmpty()) {
            this.title = title;
        }
    }

    public void setDate(CalendarDate date) {
        if (date != null && date.isValidDate()) {
            this.date = date;
        }
    }

    public void setStartTime(String startTime) {
        if (startTime != null) {
            this.startTime = startTime;
        }
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes > 0) {
            this.durationMinutes = durationMinutes;
        }
    }

    public void setOwner(String owner) {
        if (owner != null && !owner.isEmpty()) {
            this.owner = owner;
        }
    }

    public void setLocation(String location) {
        if (location != null && !location.isEmpty()) {
            this.location = location;
        }
    }


    //Checks whether this event occurs on the given date.

    public boolean occursOn(CalendarDate otherDate) {
        return date.getMonth() == otherDate.getMonth() &&
                date.getDay() == otherDate.getDay() &&
                date.getYear() == otherDate.getYear();
    }

    //Checks whether this event is owned by the given owner.
    public boolean isOwnedBy(String ownerName) {
        return owner.equalsIgnoreCase(ownerName);
    }


    public String toString() {
        // TODO: Return event in the required format.
        return "EVENT, " + title + ", " + date + ", " + startTime + ", "
                + durationMinutes + ", " + owner + ", " + location;
    }
}



