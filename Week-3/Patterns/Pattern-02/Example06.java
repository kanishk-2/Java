/*
Example06. Growing Descending Number Triangle Starting at 5
Question: How do you print rows starting at 5 and going down to i, where i decreases from 5 to 1 (5, 54, 543, 5432, 54321)?
Output:
5
54
543
5432
54321
Logic: Run outer loop i from N (5) down to 1 and inner loop j backwards from N (5) down to i, 
printing j each time and starting a new line after each row.
*/

public class Example06 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = N; i >= 1; i--) {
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
        int i = N;

        while (i >= 1) {
            int j = N;
            while (j >= i) {
                System.out.print(j);
                j--;
            }
            System.out.println();
            i--;
        }
*/
