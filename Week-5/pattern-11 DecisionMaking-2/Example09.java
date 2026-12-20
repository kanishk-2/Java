/*
Question: How do you print a right-aligned symmetric hourglass pattern of (2 * N - 1) rows that indents inward to 1 symbol at the waist and expands back to 5 symbols?
Output:
*****
 ****
  ***
   **
    *
   **
  ***
 ****
*****

Logic:
1. Separate each row into two independent parts: leading spaces that push the shape right, and symbols that determine the visible width.
2. Notice the opposite movement across the two halves: on the upper half spaces grow (0 to 4) while width shrinks (5 to 1), and on the lower half spaces shrink (3 to 0) while width grows (2 to 5).
3. Using the Unicode symbol "\u23F6" inside the symbol loop matches the snippet's character choice (the comment shows `*`, while the code prints `\u23F6`).
*/

public class Example09 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i < 2 * N; i++) {
            if (i <= N) {
                for (int sp = 1; sp < i; sp++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= N - i + 1; j++) {
                    System.out.print("\u23F6");
                }
            } else {
                for (int sp = i; sp < 2 * N - 1; sp++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= (i - N + 1); j++) {
                    System.out.print("\u23F6");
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
                    System.out.print("\u23F6");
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
                    System.out.print("\u23F6");
                    j++;
                }
            }
            System.out.println();
            i++;
        }
*/