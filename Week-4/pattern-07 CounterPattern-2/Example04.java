/*
Q4.
Question: How do you print a 5-row triangle where row r (1 to 5) starts at r and each subsequent column jumps forward by decreasing row-step amounts (4, 3, 2, 1)?
Output:
1       
2       6       
3       7       10      
4       8       11      13      
5       9       12      14      15      

Logic:
1. Notice that the numbers 1 through 15 are laid out column-by-column: column 1 holds 1..5, column 2 holds 6..9 (4 numbers), column 3 holds 10..12 (3 numbers), column 4 holds 13..14 (2 numbers), and column 5 holds 15 (1 number).
2. Because row r only visits columns up to row r (1 item on row 1, 2 on row 2, ..., 5 on row 5), we can drive the row count from N down to 1 (`i = N` down to `1`) so the inner loop (`j` from `N` down to `i`) runs 1, 2, 3, 4, 5 times respectively.
3. Starting each row at `cnt` (1, 2, 3, 4, 5) and adding `(j - 1)` at each step adds `4`, then `3`, then `2`, then `1`—jumping straight to the next column's entry in that row.
*/

public class Example04 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt = 1;

        for (int i = N; i >= 1; i--) {
            int c = cnt;
            for (int j = N; j >= i; j--) {
                System.out.print(c + "\t");
                c = c + j - 1;
            }
            System.out.println();
            cnt++;
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt = 1;
        int i = N;

        while (i >= 1) {
            int c = cnt;
            int j = N;

            while (j >= i) {
                System.out.print(c + "\t");
                c = c + j - 1;
                j--;
            }

            System.out.println();
            cnt++;
            i--;
        }
*/
