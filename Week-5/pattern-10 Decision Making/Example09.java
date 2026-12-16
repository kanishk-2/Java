/*
Question: How do you print a grid where odd rows (1, 3, 5, ...) consist of '1's and even rows (2, 4, 6, ...) consist of uppercase letters advancing every two rows ('A', 'B', 'C', ...)?
Output:
11111
AAAAA
11111
BBBBB
11111
CCCCC
... (for N rows)

Logic:
1. Look at how rows alternate by parity of `i`: odd rows (`i % 2 != 0`) fill every column with `'1'`, while even rows (`i % 2 == 0`) fill every column with an uppercase letter.
2. Notice that the uppercase letter does *not* change on every even row—`i = 2` gives `'A'` (`64 + 1`), `i = 4` gives `'B'` (`64 + 2`), and `i = 6` gives `'C'` (`64 + 3`). Ask yourself what expression using `i` turns `2, 4, 6` into `1, 2, 3` before adding `64` and casting to `(char)`.
3. Be careful with `N`: in the snippet `N = 40` prints a 40x40 grid (which goes up to `'T'` on row 40), whereas smaller `N` values like `N = 6` keep the output compact.
*/

public class Example09 {

    public static void main(String[] args) {

        // using for loop
        int N = 6;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if (i % 2 == 0) {
                    System.out.print((char) (64 + i / 2));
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
        int N = 6;
        int i = 1;

        while (i <= N) {
            int j = 1;
            while (j <= N) {
                if (i % 2 == 0) {
                    System.out.print((char) (64 + i / 2));
                } else {
                    System.out.print("1");
                }
                j++;
            }
            System.out.println();
            i++;
        }
*/