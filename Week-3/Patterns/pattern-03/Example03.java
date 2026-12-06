/*
Example03. Shrinking Descending Triangle Starting at N
Question: How do you print rows starting from N (5) down to i, where i increases from 1 to 5 (54321, 5432, 543, 54, 5)?
Output:
54321
5432
543
54
5
Logic: Run outer loop i from 1 to N (5) and inner loop j from N down to i, printing j each time and starting a new line after each row.
*/

public class Example03 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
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
            int j = N;
            while (j >= i) {
                System.out.print(j);
                j--;
            }
            System.out.println();
            i++;
        }
*/
