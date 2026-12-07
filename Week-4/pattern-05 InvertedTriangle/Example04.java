/*
Example04. Right-Shifted Shrinking Descending Triangle (54321 to 1)
Question: How do you print rows with i from N (5) down to 1, adding (N - i) leading spaces and counting down from i to 1?
Output:
54321
 4321
  321
   21
    1
Logic: Run outer loop i from N (5) down to 1, print (N - i) leading spaces using sp from i to N - 1, print j from i down to 1, and move to the next line.
*/

public class Example04 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = N; i >= 1; i--) {
            for (int sp = i; sp < N; sp++) {
                System.out.print(" ");
            }
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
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
                System.out.print(j);
                j--;
            }

            System.out.println();
            i--;
        }
*/
