/*
Example01. Shrinking Repeating Digit Triangle (5 down to 1)
Question: How do you print a shrinking triangle where row i (from 5 down to 1) prints digit i repeated i times?
Output:
55555
4444
333
22
1
Logic: Run outer loop i from 5 down to 1 and inner loop j from 1 to i, printing i each time and moving to a new line after each row.
*/

public class Example01 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int i = 5;

        while (i >= 1) {
            int j = 1;
            while (j <= i) {
                System.out.print(i);
                j++;
            }
            System.out.println();
            i--;
        }
*/
