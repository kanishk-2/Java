/*
Question: How do you print a 5x5 grid where even-numbered columns (2, 4) are '1' and odd-numbered columns (1, 3, 5) are '0' on every row?
Output:
01010
01010
01010
01010
01010

Logic:
1. Notice this is the exact parity opposite of printing '1' on odd columns: every row has the same column sequence, and the value depends only on whether the column index `j` is even or odd.
2. Ask yourself what remainder `j % 2` produces for even columns (`2, 4`) versus odd columns (`1, 3, 5`), and how `j % 2 == 0` picks out the even positions cleanly.
3. Print `"1"` when `j % 2 == 0` and `"0"` otherwise across each row of size `N`, starting a new line after each row.
*/

public class Example04 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if (j % 2 == 0) {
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
                if (j % 2 == 0) {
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