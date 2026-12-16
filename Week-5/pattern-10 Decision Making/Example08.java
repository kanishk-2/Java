/*
Question: How do you print a 5x5 grid where odd rows (1, 3, 5) repeat uppercase letters ('A', 'C', 'E') and even rows (2, 4) repeat lowercase letters ('b', 'd')?
Output:
AAAAA
bbbbb
CCCCC
ddddd
EEEEE

Logic:
1. Notice that every character in a given row is identical, and the letter changes only from one row `i` (`1` to `5`) to the next. Think about how row `i` maps to the `i`-th letter of the alphabet (`1 -> A/a`, `2 -> B/b`, `3 -> C/c`, `4 -> D/d`, `5 -> E/e`).
2. In ASCII, uppercase `'A'` starts at `65` (`64 + 1`) and lowercase `'a'` starts at `97` (`96 + 1`). Ask yourself how adding `i` to `64` vs. `96` and casting to `(char)` produces the matching uppercase or lowercase letter for row `i`.
3. Use row parity (`i % 2 == 1` vs. `else`) to pick uppercase (`64 + i`) on odd rows and lowercase (`96 + i`) on even rows across all `N` columns of each row.
*/

public class Example08 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if (i % 2 == 1) {
                    System.out.print((char) (64 + i));
                } else {
                    System.out.print((char) (96 + i));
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
                if (i % 2 == 1) {
                    System.out.print((char) (64 + i));
                } else {
                    System.out.print((char) (96 + i));
                }
                j++;
            }
            System.out.println();
            i++;
        }
*/