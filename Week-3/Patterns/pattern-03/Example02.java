/*
Example02. Shrinking Descending Triangle Starting at i
Question: How do you print rows starting from i (5 down to 1) and counting down to 1 (54321, 4321, 321, 21, 1)?
Output:
54321
4321
321
21
1
Logic: Run outer loop i from 5 down to 1 and inner loop j from i down to 1, printing j each time and starting a new line after each row.
*/

public class Example02 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 5; i >= 1; i--) {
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
        int i = 5;

        while (i >= 1) {
            int j = i;
            while (j >= 1) {
                System.out.print(j);
                j--;
            }
            System.out.println();
            i--;
        }
*/
