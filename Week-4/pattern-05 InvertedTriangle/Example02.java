/*
Example02. Right-Shifted Shrinking Repeating Digit Triangle (55555 to 1)
Question: How do you print rows from i = N (5) down to 1 with leading spaces increasing from 0 to 4 and digit i printed i times?
Output:
55555
 4444
  333
   22
    1
Logic: Run outer loop i from N (5) down to 1, print (N - i) leading spaces using sp from i to N - 1, print i repeated i times using j from i down to 1, and move to the next line.
*/

public class Example02 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = N; i >= 1; i--) {
            for (int sp = i; sp < N; sp++) {
                System.out.print(" ");
            }
            for (int j = i; j >= 1; j--) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int i = N;

        while (i >= 1) {
            int sp = i;
            while (sp < N) {
                System.out.print(" ");
                sp++;
            }

            int j = i;
            while (j >= 1) {
                System.out.print(i);
                j--;
            }

            System.out.println();
            i--;
        }
*/
