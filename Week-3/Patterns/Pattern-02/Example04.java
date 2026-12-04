/*
Example04. Decreasing Repeated Row Number Triangle
Question: How do you print rows starting with 5 repeated once, 4 repeated twice, down to 1 repeated five times?
Output:
5
44
333
2222
11111
Logic: Run outer loop i from N (5) down to 1 and inner loop j from N (5) down to i,
 printing i in each iteration and starting a new line after each row.
*/

public class Example04 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = N; i >= 1; i--) {
            for (int j = N; j >= i; j--) {
                System.out.print(i);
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
                System.out.print(i);
                j--;
            }
            System.out.println();
            i--;
        }
*/
