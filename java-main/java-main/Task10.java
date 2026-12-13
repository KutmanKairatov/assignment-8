import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Task10 {
    static class Book {
        String title;
        String author;
        int year;

        Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        public String toString() {
            return title + " " + author + " " + year;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<Book> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().trim().split(" ");
            int year = Integer.parseInt(parts[parts.length - 1]);
            String author = parts[parts.length - 2];
            String title = String.join(" ", Arrays.copyOfRange(parts, 0, parts.length - 2));
            list.add(new Book(title, author, year));
        }

        for (Book b : list) {
            if (b.year > 2000) {
                System.out.println(b);
            }
        }
    }
}
