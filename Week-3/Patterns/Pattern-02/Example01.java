/*
Example01. Repeated Row Number Triangle
Question: How do you print a right-aligned row number triangle where row i repeats i times up to N = 5?
Output:
1
22
333
4444
55555
Logic: Run outer loop i from 1 to N (5) and 
inner loop j from 1 to i, printing i each time 
and moving to a new line after each row.
*/

public class Example01 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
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
        int i = 1;

        while (i <= N) {
            int j = 1;
            while (j <= i) {
                System.out.print(i);
                j++;
            }
            System.out.println();
            i++;
        }
*/
