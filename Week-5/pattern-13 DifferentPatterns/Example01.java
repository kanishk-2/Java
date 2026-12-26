/*
Question: Print a repeating-digit hollow pyramid of height N (N = 5) where the
first row is solid and subsequent rows have digits on both sides with a center gap.

Expected Output:
555555555
4444 4444
333   333
22     22
1       1
*/
public class Example01 {
    public static void main(String[] args) {
        int N = 5;

        // Forward outer loop (Example02 style): i = 1..N, digit = N - i + 1
        for (int i = 1; i <= N; i++) {
            int digit = N - i + 1;

            if (i == 1) {
                for (int j = 1; j < 2 * N; j++) {
                    System.out.print(digit);
                }
            } else {
                for (int j = i; j <= N; j++) {
                    System.out.print(digit);
                }
                for (int sp = 1; sp <= 2 * i - 3; sp++) {
                    System.out.print(" ");
                }
                for (int j = i; j <= N; j++) {
                    System.out.print(digit);
                }
            }
            System.out.println();
        }

        /*
        Alternative solution (Example01 reverse outer-loop style):
        for (int i = N; i >= 1; i--) {
            if (i == N) {
                for (int j = 1; j < 2 * N; j++) {
                    System.out.print(i);
                }
            } else {
                for (int j = 1; j <= i; j++) {
                    System.out.print(i);
                }
                for (int sp = 1; sp <= 2 * (N - i + 1) - 3; sp++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= i; j++) {
                    System.out.print(i);
                }
            }
            System.out.println();
        }

        Equivalent while-loop version (forward style):
        int i = 1;
        while (i <= N) {
            int digit = N - i + 1;
            if (i == 1) {
                int j = 1;
                while (j < 2 * N) {
                    System.out.print(digit);
                    j++;
                }
            } else {
                int j = i;
                while (j <= N) {
                    System.out.print(digit);
                    j++;
                }
                int sp = 1;
                while (sp <= 2 * i - 3) {
                    System.out.print(" ");
                    sp++;
                }
                j = i;
                while (j <= N) {
                    System.out.print(digit);
                    j++;
                }
            }
            System.out.println();
            i++;
        }
        */
    }
}