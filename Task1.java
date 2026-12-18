import java.util.Scanner;

public class Task1 {
    static int calls;

    static int sumDigits(int n, int base) {
        calls++;

        if (n < base) {
            return n;
        }

        return n % base + sumDigits(n / base, base);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n1 = in.nextInt();
        int b1 = in.nextInt();

        calls = 0;
        int result1 = sumDigits(n1, b1);
        System.out.println(result1 + " (calls: " + calls + ")");

        int n2 = in.nextInt();
        int b2 = in.nextInt();

        calls = 0;
        int result2 = sumDigits(n2, b2);
        System.out.println(result2 + " (calls: " + calls + ")");

        in.close();
    }
}