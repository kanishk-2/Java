/*
Example01. Right-Shifted Shrinking Repeating Digit Triangle (11111 to 5)
Question: How do you print rows from i = 1 to N (5) with leading spaces shifting right each row and digit i printed (N - i + 1) times?
Output:
11111
 2222
  333
   44
    5
Logic: Run outer loop i from 1 to N (5), print spaces while sp > N - i + 1 (0, 1, 2, 3, 4 spaces), print i repeated from j = i to N, and move to the next line.
*/

public class Example01 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
            for (int sp = N; sp > N - i + 1; sp--) {
                System.out.print(" ");
            }
            for (int j = i; j <= N; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int i = 1;

        while (i <= N) {
            int sp = N;
            while (sp > N - i + 1) {
                System.out.print(" ");
                sp--;
            }

            int j = i;
            while (j <= N) {
                System.out.print(i);
                j++;
            }

            System.out.println();
            i++;
        }
*/
