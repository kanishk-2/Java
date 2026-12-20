/*
Question: How do you print a right-aligned symmetric hourglass number pattern where every row counts upward from 1 to its current width?
Output:
12345
 1234
  123
   12
    1
   12
  123
 1234
12345

Logic:
1. Start from the same leading-space and width structure as the previous two hourglasses so rows indent and contract/expand identically.
2. Ask yourself whether the value inside a row depends on the row index or just resets to 1 at the start of every line.
3. Because every row begins at 1 and increments with j up to the row's width, printing j in both halves gives the desired output.
*/

public class Example12 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i < 2 * N; i++) {
            if (i <= N) {
                for (int sp = 1; sp < i; sp++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= N - i + 1; j++) {
                    System.out.print(j);
                }
            } else {
                for (int sp = i; sp < 2 * N - 1; sp++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= (i - N + 1); j++) {
                    System.out.print(j);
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
                    System.out.print(j);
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
                    System.out.print(j);
                    j++;
                }
            }
            System.out.println();
            i++;
        }
*/