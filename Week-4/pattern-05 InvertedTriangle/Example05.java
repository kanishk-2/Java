/*
Example05. Right-Shifted Shrinking Descending Triangle Starting at N (54321 to 5)
Question: How do you print rows with i from 1 to N (5), adding (i - 1) leading spaces and counting down from N (5) to i?
Output:
54321
 5432
  543
   54
    5
Logic: Run outer loop i from 1 to N (5), print (i - 1) leading spaces using sp from 1 to i - 1, print j from N down to i, and move to the next line.
*/

public class Example05 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
            for (int sp = 1; sp < i; sp++) {
                System.out.print(" ");
            }
            for (int j = N; j >= i; j--) {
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
            int sp = 1;
            while (sp < i) {
                System.out.print(" ");
                sp++;
            }

            int j = N;
            while (j >= i) {
                System.out.print(j);
                j--;
            }

            System.out.println();
            i++;
        }
*/
