/*
Question: How do you print a 5x5 grid of '1's where the main diagonal (top-left to bottom-right) is replaced with '0'?
Output:
01111
10111
11011
11101
11110

Logic:
1. List the `(row, col)` coordinates where `'0'` appears in the 5x5 grid: `(1, 1)`, `(2, 2)`, `(3, 3)`, `(4, 4)`, and `(5, 5)`. Think about how the row index and column index compare at each of these positions.
2. Along the main diagonal, the row position and column position are equal (`i == j`). Whether `i` counts up (`1` to `N`) or down (`N` to `1`) while `j` scans `1` to `N`, `i == j` pinpoints that exact diagonal line.
3. Print `"0"` when `i == j` and `"1"` for every off-diagonal cell, moving to a new line after each row.
*/

public class Example07 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = N; i >= 1; i--) {
            for (int j = 1; j <= N; j++) {
                if (i == j) {
                    System.out.print("0");
                } else {
                    System.out.print("1");
                }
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
            int j = 1;
            while (j <= N) {
                if (i == j) {
                    System.out.print("0");
                } else {
                    System.out.print("1");
                }
                j++;
            }
            System.out.println();
            i--;
        }
*/