public class MonthView {

    private int month;
    private int year;
    private int[][] days;


    //Constructor
    public MonthView(int month, int year) {
        this.month = month;
        this.year = year;
        this.days = new int[6][7];

        // TODO: Consider validating month and year before building the month.
        buildMonth();
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public int[][] getDays() {
        return days;
    }

    //2D array
    public void buildMonth() {
        // TODO: Clear the array first by setting all values to 0.
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 7; c++) {
                days[r][c] = 0;
            }
        }

        // TODO: Determine the starting column.
        int startCol = CalendarDate.dayOfWeek(month, 1, year);

        // TODO: Determine the number of days in the month.
        int numberOfDays = CalendarDate.daysInMonth(month, year);

        // TODO: Use loops to fill days[row][col] with day numbers.

        int r = 0;
        int c = startCol;

        for (int dayNumber = 1; dayNumber <= numberOfDays; dayNumber++) {
            days[r][c] = dayNumber;
            c++;
            if (c == 7) {
                c = 0;
                r++;
            }
        }

    }


    public void printMonth() {
// TODO: Print month name and year.
        System.out.println(monthName(month) + " " + year);

        // TODO: Print weekday header.
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // TODO: Print all 6 rows and 7 columns.
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 7; c++) {
                //TODO: Print blanks for cells that contain 0.
                if (days[r][c] == 0) {
                    System.out.print("    ");
                } else {
                    System.out.printf("%3d ", days[r][c]);
                }
            }
            System.out.println();

        }

    }

    //Returns the English name of the month.
    public static String monthName(int month) {
        // TODO: Return the correct month name.
        if (month == 1) return "January";
        if (month == 2) return "February";
        if (month == 3) return "March";
        if (month == 4) return "April";
        if (month == 5) return "May";
        if (month == 6) return "June";
        if (month == 7) return "July";
        if (month == 8) return "August";
        if (month == 9) return "September";
        if (month == 10) return "October";
        if (month == 11) return "November";
        if (month == 12) return "December";
        return "";
    }

}



