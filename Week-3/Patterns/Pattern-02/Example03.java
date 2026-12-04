/*
Example03. Descending Number Triangle (i down to 1)
Question: How do you print numbers starting from i down to 1 in each row for N = 5 rows?
Output:
1
21
321
4321
54321
Logic: Run outer loop i from 1 to N (5) and inner loop j backwards from i down to 1, 
printing j each time and moving to a new line after each row.
*/

public class Example03 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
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
        int i = 1;

        while (i <= N) {
            int j = i;
            while (j >= 1) {
                System.out.print(j);
                j--;
            }
            System.out.println();
            i++;
        }
*/
