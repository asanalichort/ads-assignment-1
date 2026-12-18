import java.util.Scanner;

public class Task3 {
    static long callsSlow;
    static long callsFast;

    static long slow(long a, int n, long m) {
        callsSlow++;

        if (n == 0) {
            return 1 % m;
        }

        return (a * slow(a, n - 1, m)) % m;
    }

    static long fast(long a, int n, long m) {
        callsFast++;

        if (n == 0) {
            return 1 % m;
        }

        long half = fast(a, n / 2, m);
        long result = (half * half) % m;

        if (n % 2 == 1) {
            result = (result * a) % m;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long a = in.nextLong();
        int n = in.nextInt();
        long m = in.nextLong();

        if (n < 0 || m <= 0) {
            System.out.println("Use n >= 0 and m > 0");
            return;
        }

        a = (a % m + m) % m;

        System.out.println("Slow: " + slow(a, n, m)
                + " (calls: " + callsSlow + ")");
        System.out.println("Fast: " + fast(a, n, m)
                + " (calls: " + callsFast + ")");
    }
}