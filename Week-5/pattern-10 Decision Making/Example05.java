/*
Question: How do you print a 5x5 grid where odd-numbered columns (1, 3, 5) are '1' and even-numbered columns (2, 4) are '0' on every row?
Output:
10101
10101
10101
10101
10101

Logic:
1. Observe that in a 5x5 grid, the first, middle, and last columns (1, 3, 5) are all odd column indices (`j % 2 == 1`). Think about how checking odd vs. even column index generalizes to any grid size `N` without listing individual column numbers.
2. Because every row has the same vertical column layout, testing `j % 2 == 1` inside the inner column loop prints `"1"` for odd columns and `"0"` for even columns.
3. Wrap the inner column loop inside an outer row loop of size `N` and start a new line after each row.
*/

public class Example05 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if (j % 2 == 1) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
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
            while (j <= N) {
                if (j % 2 == 1) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
                j++;
            }
            System.out.println();
            i++;
        }
*/