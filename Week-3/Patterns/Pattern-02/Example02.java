/*
Example02. Ascending Number Triangle (1 to i)
Question: How do you print numbers from 1 up to i in each row for N = 5 rows?
Output:
1
12
123
1234
12345
Logic: Run outer loop i from 1 to N (5) and inner loop j from 1 to i, 
printing j in each step and starting a new line after each row.
*/

public class Example02 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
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
            int j = 1;
            while (j <= i) {
                System.out.print(j);
                j++;
            }
            System.out.println();
            i++;
        }
*/
