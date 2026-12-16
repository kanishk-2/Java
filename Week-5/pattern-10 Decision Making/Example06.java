/*
Question: How do you print a 5x5 grid of '1's where the anti-diagonal (from top-right to bottom-left) is replaced with '0'?
Output:
11110
11101
11011
10111
01111

Logic:
1. Map the positions of `'0'` on a 5x5 grid using 1-based `(row, col)` coordinates: `(1, 5)`, `(2, 4)`, `(3, 3)`, `(4, 2)`, and `(5, 1)`. Ask yourself what mathematical relationship stays constant across every one of those coordinate pairs.
2. Adding row and column (`i + j`) gives `6` in every single `'0'` cell (`1+5=6`, `2+4=6`, `3+3=6`, `4+2=6`, `5+1=6`), which equals `N + 1` when `N = 5`.
3. Use `if ((i + j) == N + 1)` to print `"0"` along that anti-diagonal and `"1"` everywhere else in the `N x N` grid.
*/

public class Example06 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if ((i + j) == N + 1) {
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
        int i = 1;

        while (i <= N) {
            int j = 1;
            while (j <= N) {
                if ((i + j) == N + 1) {
                    System.out.print("0");
                } else {
                    System.out.print("1");
                }
                j++;
            }
            System.out.println();
            i++;
        }
*/