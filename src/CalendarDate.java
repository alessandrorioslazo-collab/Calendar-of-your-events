public class CalendarDate {

    private int month;
    private int day;
    private int year;


    //Constructor
    public CalendarDate(int month, int day, int year) {
        if (isValidDate(month, day, year)) {
            this.month = month;
            this.day = day;
            this.year = year;
        } else {
            System.out.println("Invalid date");
        }
    }


    //Getters
    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public int getYear() {
        return year;
    }


    //Setters
    public void setMonth(int month) {
        if (month >= 1 && month <= 12) {
            this.month = month;
        }
    }

    public void setDay(int day) {
        if (day >= 1 && day <= daysInMonth(this.month, this.year))
            this.day = day;
    }


    public void setYear(int year) {

        if (year >= 1) {
            this.year = year;
        }
    }


    //Leap year logic
    public boolean isLeapYear() {
        if (year % 400 == 0) {
            return true;

        } else if (year % 100 == 0) {
            return false;

        } else if (year % 4 == 0) {
            return true;

        } else {
            return false;
        }
    }


    //Returns the number of days in this object's month.
    //used in various classes

    public static boolean isValidDate(int month, int day, int year) {
        //Sets the valid months between 1 and 12
        if (month < 1 || month > 12) {
            return false;
        }

        //Sets valid years starting from 1
        if (year < 1) {
            return false;
        }

        //If the day is less than 1 or greater than the number of days in that month, it is invalid
        if (day < 1 || day > daysInMonth(month, year)) {
            return false;
        }

        return true;
    }


    public int daysInMonth() {

        //If it is a leap year, set February to 29 days, otherwise set it to 28
        if (month == 2) {
            if (isLeapYear(year)) {
                return 29;
            } else {
                return 28;
            }
        }

        //Set months to 30 or 31 days respectively
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        } else {
            return 31;
        }
    }

    //Static leap year
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;

        } else if (year % 100 == 0) {
            return false;

        } else if (year % 4 == 0) {
            return true;

        } else {
            return false;
        }
    }

    //Days in month static
    public static int daysInMonth(int month, int year) {
        //If it is a leap year, set February to 29 days, otherwise set it to 28
        if (month == 2) {
            if (isLeapYear(year)) {
                return 29;
            } else {
                return 28;
            }
        }

        //Set months to 30 or 31 days respectively
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        } else {
            return 31;
        }
    }

    //Is valid date static
    public boolean isValidDate() {
        return isValidDate(this.month, this.day, this.year);
    }


    public static int dayOfWeek(int month, int day, int year) {

        //1 Months 1 and 2 are trated as the 13th and 14th of the previous year
        if (month == 1 || month == 2) {
            month += 12;
            year -= 1;
        }

        //2 Separate 2026 into 20 and 26
        //First two digits
        int k = year % 100;
        int j = year / 100;

        //3 Plug in formula
        int h = (day + (13 * (month + 1) / 5) + k + (k / 4) + (j / 4) + (5 * j)) % 7;

        // This converts the formula result to the correct format, where 0 represents Sunday
        return (h + 6) % 7;
    }


    //Returns the date in MM/DD/YYYY
    public String toString() {

        return String.format("%02d/%02d/%04d", month, day, year);
    }
}


