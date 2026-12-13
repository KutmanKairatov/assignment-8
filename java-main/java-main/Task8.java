import java.util.Scanner;

public class Task8 {
    static class Fraction {
        int numerator;
        int denominator;

        Fraction(int numerator, int denominator) {
            this.numerator = numerator;
            this.denominator = denominator;
        }

        Fraction add(Fraction other) {
            int top = numerator * other.denominator + other.numerator * denominator;
            int bottom = denominator * other.denominator;
            int g = gcd(Math.abs(top), Math.abs(bottom));
            if (bottom < 0) {
                g = -g;
            }
            return new Fraction(top / g, bottom / g);
        }

        static int gcd(int a, int b) {
            while (b != 0) {
                int t = a % b;
                a = b;
                b = t;
            }
            return a;
        }

        public String toString() {
            return numerator + "/" + denominator;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fraction a = new Fraction(sc.nextInt(), sc.nextInt());
        Fraction b = new Fraction(sc.nextInt(), sc.nextInt());

        if (a.denominator == 0 || b.denominator == 0) {
            System.out.println("Denominator cannot be zero");
        } else {
            System.out.println(a.add(b));
        }
    }
}
