/*
Question: How do you print a right-aligned symmetric hourglass number pattern where each row repeats its shrinking-then-growing length digit (55555 down to 1 and back to 55555)?
Output:
55555
 4444
  333
   22
    1
   22
  333
 4444
55555

Logic:
1. Reuse the same space-plus-width hourglass skeleton from Example09 so leading spaces and row lengths match on every line.
2. Instead of printing a fixed symbol, determine the row's repeated value from its current length: `(N - i + 1)` on the upper half and `(i - N + 1)` on the lower half.
3. Print that computed digit inside the inner repetition loop, then end the row with a newline.
*/

public class Example10 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i < 2 * N; i++) {
            if (i <= N) {
                for (int sp = 1; sp < i; sp++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= N - i + 1; j++) {
                    System.out.print(N - i + 1);
                }
            } else {
                for (int sp = i; sp < 2 * N - 1; sp++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= (i - N + 1); j++) {
                    System.out.print(i - N + 1);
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
                    System.out.print(N - i + 1);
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
                    System.out.print(i - N + 1);
                    j++;
                }
            }
            System.out.println();
            i++;
        }
*/