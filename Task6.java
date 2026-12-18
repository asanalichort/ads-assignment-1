import java.util.Scanner;

public class Task6 {
    static int calls;
    static int moves;

    static void hanoi(int n, char from, char aux, char to) {
        calls++;

        if (n == 0) {
            return;
        }

        hanoi(n - 1, from, to, aux);

        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves++;

        hanoi(n - 1, aux, from, to);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        if (n < 0) {
            System.out.println("n must be >= 0");
            return;
        }

        hanoi(n, 'A', 'B', 'C');

        System.out.println("Moves: " + moves);
        System.out.println("Calls: " + calls);
    }
}