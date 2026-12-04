/*
Example05. Suffix Number Triangle Ending at 5
Question: How do you print rows ending with 5 where each row starts from i up to 5 (5, 45, 345, 2345, 12345)?
Output:
5
45
345
2345
12345
Logic: Run outer loop i from N (5) down to 1 and inner loop j from i up to N (5), 
printing j each time and starting a new line after each row.
*/

public class Example05 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = N; i >= 1; i--) {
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
        int i = N;

        while (i >= 1) {
            int j = i;
            while (j <= N) {
                System.out.print(j);
                j++;
            }
            System.out.println();
            i--;
        }
*/
