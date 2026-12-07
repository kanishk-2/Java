/*
Example03. Right-Aligned Growing Ascending Number Triangle (1 to 12345)
Question: How do you print a right-aligned triangle where row i (from 1 to 5) has (N - i) leading spaces followed by numbers from 1 up to i?
Output:
    1
   12
  123
 1234
12345
Logic: Run outer loop i from 1 to N (5), print (N - i) leading spaces using sp from i to N - 1, then print numbers 1 to i using j, and move to the next line.
*/

public class Example03 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
            for (int sp = i; sp < N; sp++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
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
            int sp = i;
            while (sp < N) {
                System.out.print(" ");
                sp++;
            }

            int j = 1;
            while (j <= i) {
                System.out.print(j);
                j++;
            }

            System.out.println();
            i++;
        }
*/
