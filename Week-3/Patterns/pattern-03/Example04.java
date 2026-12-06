/*
Example04. Shrinking Repeating Digit Triangle (1 down to 5)
Question: How do you print a shrinking triangle where row i (from 1 to 5) prints digit i repeated (N - i + 1) times?
Output:
11111
2222
333
44
5
Logic: Run outer loop i from 1 to N (5) and inner loop j from i to N (which runs 5, 4, 3, 2, 1 times), printing i each time and moving to a new line after each row.
*/

public class Example04 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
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
            int j = i;
            while (j <= N) {
                System.out.print(i);
                j++;
            }
            System.out.println();
            i++;
        }
*/
