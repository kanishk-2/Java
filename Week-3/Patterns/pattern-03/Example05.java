/*
Example05. Shrinking Ascending Triangle Starting at 1
Question: How do you print rows starting from 1 up to i, where i decreases from 5 down to 1 (12345, 1234, 123, 12, 1)?
Output:
12345
1234
123
12
1
Logic: Run outer loop i from 5 down to 1 and inner loop j from 1 to i, printing j each time and moving to a new line after each row.
*/

public class Example05 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 5; i >= 1; i--) {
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
        int i = 5;

        while (i >= 1) {
            int j = 1;
            while (j <= i) {
                System.out.print(j);
                j++;
            }
            System.out.println();
            i--;
        }
*/
