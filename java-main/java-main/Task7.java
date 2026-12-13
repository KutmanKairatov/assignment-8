import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Task7 {
    static class Student {
        String name;
        int mathScore;
        int physicsScore;
        int chemistryScore;

        Student(String name, int mathScore, int physicsScore, int chemistryScore) {
            this.name = name;
            this.mathScore = mathScore;
            this.physicsScore = physicsScore;
            this.chemistryScore = chemistryScore;
        }

        double average() {
            return (mathScore + physicsScore + chemistryScore) / 3.0;
        }

        boolean hasPassed() {
            return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Student> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new Student(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextInt()));
        }

        for (Student s : list) {
            if (s.hasPassed()) {
                System.out.printf(Locale.US, "%s %.1f%n", s.name, s.average());
            }
        }
    }
}
