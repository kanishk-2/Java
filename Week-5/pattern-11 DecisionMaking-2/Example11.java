/*
Question: How do you print a right-aligned symmetric hourglass number pattern where each row repeats its mirrored row coordinate (11111 down to 5 and back to 11111)?
Output:
11111
 2222
  333
   44
    5
   44
  333
 2222
11111

Logic:
1. Keep the exact space and width loops from Example10, since the indentation and counts per row are identical.
2. Notice the difference in what is printed: the upper half uses the row index i directly (1..5), while the lower half reflects i back around N using `(2 * N - i)` (4, 3, 2, 1).
3. Printing that digit across each row's active width produces the inverted digit hourglass.
*/

public class Example11 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i < 2 * N; i++) {
            if (i <= N) {
                for (int sp = 1; sp < i; sp++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= N - i + 1; j++) {
                    System.out.print(i);
                }
            } else {
                for (int sp = i; sp < 2 * N - 1; sp++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= (i - N + 1); j++) {
                    System.out.print(2 * N - i);
                }
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int i = 1;

        while (i < 2 * N) {
            if (i <= N) {
                int sp = 1;
                while (sp < i) {
                    System.out.print(" ");
                    sp++;
                }
                int j = 1;
                while (j <= N - i + 1) {
                    System.out.print(i);
                    j++;
                }
            } else {
                int sp = i;
                while (sp < 2 * N - 1) {
                    System.out.print(" ");
                    sp++;
                }
                int j = 1;
                while (j <= (i - N + 1)) {
                    System.out.print(2 * N - i);
                    j++;
                }
            }
            System.out.println();
            i++;
        }
*/