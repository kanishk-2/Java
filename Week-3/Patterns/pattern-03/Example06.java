/*
Example06. Shrinking Ascending Triangle Ending at N
Question: How do you print rows starting from i up to N (5), 
where i increases from 1 to 5 (12345, 2345, 345, 45, 5)?

Output:
12345
2345
345
45
5
Logic: Run outer loop i from 1 to N (5) and inner loop j from i to N, printing j each time and moving to a new line after each row.
*/

public class Example06 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
            for (int j = i; j <= N; j++) {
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
            int j = i;
            while (j <= N) {
                System.out.print(j);
                j++;
            }
            System.out.println();
            i++;
        }
*/
