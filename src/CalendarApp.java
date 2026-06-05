import java.util.Scanner;

public class CalendarApp {

    // 1. Reads calendar events from the user.
    // 2. Stores events in a fixed-size array.
    //3. Processes commands such as print, month, on, owned by, help, and quit.

    public static final int MAX_EVENTS = 100;

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        CalendarEvent[] events = new CalendarEvent[MAX_EVENTS];
        int eventCount = 0;

        System.out.println("Enter calendar events.");
        System.out.println("Format:");
        System.out.println("EVENT, title, MM/DD/YYYY, startTime, durationMinutes, owner, location");
        System.out.println("Type Done when finished.");

        // -------------------------
        // User Input Phase
        // -------------------------
        String line = keyboard.nextLine();

        while (!line.equalsIgnoreCase("Done")) {
            CalendarEvent event = parseEvent(line);

            if (event == null) {
                System.out.println("Invalid input. Please re-enter the event.");
            } else if (eventCount >= MAX_EVENTS) {
                System.out.println("Event array is full. Cannot add more events.");
            } else {
                events[eventCount] = event;
                eventCount++;
            }

            line = keyboard.nextLine();
        }

        // -------------------------
        // Command Phase
        // -------------------------
        System.out.println("Enter a command. Type help to see valid commands.");

        String command = keyboard.nextLine();

        while (!command.equalsIgnoreCase("quit")) {
            processCommand(command, events, eventCount);
            command = keyboard.nextLine();
        }

        keyboard.close();


    }


    //EVENT, title, MM/DD/YYYY, startTime, durationMinutes, owner, location
    public static CalendarEvent parseEvent(String line) {
        // TODO: Split the line by commas.
        String[] parts = line.split(",");

        // TODO: Check that there are exactly 7 fields.
        if (parts.length < 7) {
            return null;
        }

        // TODO: Check that the first field is EVENT.
        // Trim primero
        for (int i = 0; i < parts.length; i++) {
            parts[i] = parts[i].trim();
        }

// Check EVENT después
        if (!parts[0].equals("EVENT")) {
            return null;
        }

        // TODO: Validate title, date, startTime, duration, owner, and location.
        //title
        if (isBlank(parts[1])) return null;

        //date
        CalendarDate date = parseDate(parts[2]);
        if (date == null) return null;

        //startTime
        if (isBlank(parts[3])) return null;

        //duration
        //didn't exist, you create it
        if (isBlank(parts[4])) return null;
        int duration = Integer.parseInt(parts[4]);
        if (duration <= 0) return null;
        //posible error

        //owner
        if (isBlank(parts[5])) return null;

        //location
        if (isBlank(parts[6])) return null;

        // TODO: Create and return a CalendarEvent object.
        return new CalendarEvent(parts[1], date, parts[3], duration, parts[5], parts[6]);
    }

    //Parses a date string in MM/DD/YYYY format.
    public static CalendarDate parseDate(String dateText) {
        // TODO: Split dateText by "/".
        String[] parts = dateText.split("/");

        // TODO: Check that it has exactly 3 parts.
        if (parts.length != 3) {
            return null;
        }

        // TODO: Parse month, day, and year as integers.
        int month = Integer.parseInt(parts[0]);
        int day = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        // TODO: Validate the date using CalendarDate.isValidDate.
        if (!CalendarDate.isValidDate(month, day, year)) {
            return null;
        }

        // TODO: Return a CalendarDate object if valid.
        return new CalendarDate(month, day, year);
    }


    //Parses a month command argument in MM/YYYY format.
    //return int array of length 2: {month, year}, or null if invalid

    public static int[] parseMonthYear(String monthText) {
        // TODO: Split monthText by "/".
        String[] parts1 = monthText.split("/");

        // TODO: Check that it has exactly 2 parts.
        if (parts1.length != 2) {
            return null;
        }

        // TODO: Parse month and year.
        int month = Integer.parseInt(parts1[0]);
        int year = Integer.parseInt(parts1[1]);

        // TODO: Validate month and year.
        if (month < 1 || month > 12) return null;
        if (year < 1) return null;

        // TODO: Return new int[] {month, year}.
        return new int[]{month, year};
    }

    //if user writes this
    public static void processCommand(String command, CalendarEvent[] events, int eventCount) {

        // TODO: If command is print, call printEvents.
        if (command.equals("print")) {
            printEvents(events, eventCount);

            // TODO: If command starts with "month ", parse the month/year,
        } else if (command.startsWith("month ")) {
            //This takes off month, we only need the date, month text equals mm/yyyy now
            String monthText = command.substring(6);

            //Two chunks of text in mm/yyyy, two indexes of an array. They were strings
            //We will convert them into numbers inside an array
            int[] monthYear = parseMonthYear(monthText);

            //If there are no typos, it creates the calendar in this scenario and prints it
            if (monthYear != null) {
                MonthView mv = new MonthView(monthYear[0], monthYear[1]);
                mv.printMonth();
            }


            //TODO: If command starts with "on ", parse the date and call printEventsOnDate.
        } else if (command.startsWith("on ")) {
            String OnText = command.substring(3);

            CalendarDate date = parseDate(OnText);
            if (date != null) {
                printEventsOnDate(events, eventCount, date);
            }

            // TODO: If command starts with "owned by ", extract the owner name
            // and call printEventsOwnedBy.
        } else if (command.startsWith("owned by ")) {
            String owner = command.substring(9);
            printEventsOwnedBy(events, eventCount, owner);


            // TODO: If command is help, call printHelp.
        } else if (command.equals("help")) {
            printHelp();

            // TODO: Otherwise, print the unknown command message.
        } else {
            System.out.println("Unknown");
        }

    }

    //Prints the amount of events from the array events
    public static void printEvents(CalendarEvent[] events, int eventCount) {
        //event count counts the number of events in the events array,
        // and events comes from the calendarevent class
        // TODO: Print all events.
        if (eventCount == 0) {
            System.out.println("No events found");
        } else {
            for (int i = 0; i < eventCount; i++) {
                System.out.println(events[i]);
            }
        }
    }

    //Prints all events that occur on the given date.

    public static void printEventsOnDate(CalendarEvent[] events, int eventCount, CalendarDate date) {
        boolean found = false;
        for (int i = 0; i < eventCount; i++) {
            if (events[i].occursOn(date)) {
                System.out.println(events[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No events found.");
    }

    //Prints all events owned by the given owner.
    public static void printEventsOwnedBy(CalendarEvent[] events, int eventCount, String owner) {
        boolean found = false;
        for (int i = 0; i < eventCount; i++) {
            if (events[i].isOwnedBy(owner)) {
                System.out.println(events[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No events found.");
    }


    public static void printHelp() {
        System.out.println("Valid commands:");
        System.out.println("print");
        System.out.println("month MM/YYYY");
        System.out.println("on MM/DD/YYYY");
        System.out.println("owned by ownerName");
        System.out.println("help");
        System.out.println("quit");
    }

//Checks whether a string is null or empty after trimming.

    public static boolean isBlank(String text) {
        return text == null || text.trim().length() == 0;
    }
}



