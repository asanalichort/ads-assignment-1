import java.util.Scanner;

public class Task7 {
    static long calls;

    static void generate(int n, String word, char last) {
        calls++;

        if (word.length() == n) {
            System.out.println(word);
            return;
        }

        generate(n, word + "a", 'a');

        if (last != 'b') {
            generate(n, word + "b", 'b');
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        if (n < 0) {
            System.out.println("n must be >= 0");
            return;
        }

        generate(n, "", ' ');
        System.out.println("calls: " + calls);
    }
}