import java.util.Scanner;

class Fraction {
    int numerator, denominator;

    Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
        reduce();
    }

    // НОД по алгоритму Евклида
    private int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return Math.abs(a);
    }

    private void reduce() {
        int g = gcd(numerator, denominator);
        numerator /= g;
        denominator /= g;
    }

    Fraction add(Fraction other) {
        int num = this.numerator * other.denominator + other.numerator * this.denominator;
        int den = this.denominator * other.denominator;
        return new Fraction(num, den);   // конструктор сам сократит
    }

    public String toString() {
        return numerator + "/" + denominator;
    }
}

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fraction a = new Fraction(sc.nextInt(), sc.nextInt());
        Fraction b = new Fraction(sc.nextInt(), sc.nextInt());
        System.out.println(a.add(b));
    }
}
