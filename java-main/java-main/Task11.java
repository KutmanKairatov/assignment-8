import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task11 {
    static class Date implements Comparable<Date> {
        int day;
        int month;
        int year;

        static final String[] MONTHS = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        static final String[] DAYS = {"Monday", "Tuesday", "Wednesday", "Thursday",
                "Friday", "Saturday", "Sunday"};

        Date() {
            this(1, 1, 2000);
        }

        Date(int day, int month, int year) {
            if (!check(day, month, year)) {
                throw new IllegalArgumentException("Invalid date: " + day + "." + month + "." + year);
            }
            this.day = day;
            this.month = month;
            this.year = year;
        }

        static boolean isLeap(int year) {
            return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
        }

        static int daysInMonth(int month, int year) {
            if (month == 2) {
                return isLeap(year) ? 29 : 28;
            }
            if (month == 4 || month == 6 || month == 9 || month == 11) {
                return 30;
            }
            return 31;
        }

        static boolean check(int d, int m, int y) {
            return y >= 1 && y <= 9999 && m >= 1 && m <= 12 && d >= 1 && d <= daysInMonth(m, y);
        }

        boolean isValidDate() {
            return check(day, month, year);
        }

        void updateDate(int d, int m, int y) {
            if (check(d, m, y)) {
                day = d;
                month = m;
                year = y;
            } else {
                System.out.println("Error: cannot update to " + d + "." + m + "." + y);
            }
        }

        int totalDays() {
            int total = day;
            for (int y = 1; y < year; y++) {
                total += isLeap(y) ? 366 : 365;
            }
            for (int m = 1; m < month; m++) {
                total += daysInMonth(m, year);
            }
            return total;
        }

        String getDayOfWeek() {
            return DAYS[(totalDays() - 1) % 7];
        }

        int calculateDifference(Date otherDate) {
            return Math.abs(totalDays() - otherDate.totalDays());
        }

        void printDate() {
            System.out.println(MONTHS[month - 1] + " " + day + ", " + year);
        }

        public int compareTo(Date other) {
            if (year != other.year) {
                return year - other.year;
            }
            if (month != other.month) {
                return month - other.month;
            }
            return day - other.day;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Date first;
        Date second;
        try {
            first = new Date(sc.nextInt(), sc.nextInt(), sc.nextInt());
            second = new Date(sc.nextInt(), sc.nextInt(), sc.nextInt());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
        first.printDate();
        second.printDate();

        try {
            new Date(29, 2, 2023);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        Date third = new Date();
        third.updateDate(15, 8, 2021);
        third.printDate();
        third.updateDate(31, 4, 2021);

        System.out.println(first.getDayOfWeek());
        System.out.println(first.calculateDifference(second));

        ArrayList<Date> list = new ArrayList<>();
        list.add(second);
        list.add(first);
        list.add(third);
        Collections.sort(list);

        System.out.println("Sorted dates:");
        for (Date d : list) {
            d.printDate();
        }
    }
}
