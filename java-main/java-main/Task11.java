import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task11 {
    static class Date implements Comparable<Date> {
        int day;
        int month;
        int year;

        Date(int day, int month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
        }

        boolean isLeapYear(int y) {
            return (y % 4 == 0 && y % 100 != 0) || y % 400 == 0;
        }

        int daysInMonth(int m, int y) {
            if (m == 2 && isLeapYear(y)) {
                return 29;
            }
            int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            return days[m - 1];
        }

        boolean isValidDate() {
            return year > 0 && month >= 1 && month <= 12 && day >= 1 && day <= daysInMonth(month, year);
        }

        void updateDate(int d, int m, int y) {
            Date newDate = new Date(d, m, y);
            if (newDate.isValidDate()) {
                day = d;
                month = m;
                year = y;
            } else {
                System.out.println("Error: invalid date");
            }
        }

        int countDays() {
            int total = day;
            for (int y = 1; y < year; y++) {
                if (isLeapYear(y)) {
                    total += 366;
                } else {
                    total += 365;
                }
            }
            for (int m = 1; m < month; m++) {
                total += daysInMonth(m, year);
            }
            return total;
        }

        String getDayOfWeek() {
            String[] week = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
            return week[(countDays() - 1) % 7];
        }

        int calculateDifference(Date otherDate) {
            return Math.abs(countDays() - otherDate.countDays());
        }

        void printDate() {
            String[] months = {"January", "February", "March", "April", "May", "June",
                    "July", "August", "September", "October", "November", "December"};
            System.out.println(months[month - 1] + " " + day + ", " + year);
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

        System.out.println("Enter first date (day month year):");
        Date first = new Date(sc.nextInt(), sc.nextInt(), sc.nextInt());

        System.out.println("Enter second date (day month year):");
        Date second = new Date(sc.nextInt(), sc.nextInt(), sc.nextInt());

        if (!first.isValidDate() || !second.isValidDate()) {
            System.out.println("Error: invalid date");
            return;
        }

        first.printDate();
        second.printDate();
        System.out.println("Day of week: " + first.getDayOfWeek());
        System.out.println("Difference in days: " + first.calculateDifference(second));

        Date third = new Date(1, 1, 2000);
        third.updateDate(15, 8, 2021);
        third.updateDate(31, 4, 2021);

        ArrayList<Date> list = new ArrayList<>();
        list.add(second);
        list.add(first);
        list.add(third);
        Collections.sort(list);

        System.out.println("Sorted dates:");
        for (Date date : list) {
            date.printDate();
        }
    }
}
