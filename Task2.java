import java.util.Scanner;

public class Task2 {
    static int calls;

    static int max(int[] a, int index) {
        calls++;

        if (index == a.length - 1) {
            return a[index];
        }

        int restMax = max(a, index + 1);
        return a[index] > restMax ? a[index] : restMax;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        if (n <= 0) {
            System.out.println("Array must not be empty");
            return;
        }

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }

        calls = 0;
        System.out.println(max(a, 0));
        System.out.println("calls: " + calls);
    }
}