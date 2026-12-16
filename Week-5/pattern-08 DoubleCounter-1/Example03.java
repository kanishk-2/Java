/*
Topic: Diagonal / Column-Stepped Number Triangles
Example03.
Question: How do you print a 5-row right triangle where the right edge ends with 5, 4, 3, 2, 1 and each row moves left by adding decreasing amounts (4, 3, 2, 1)?
Output:
5       
9       4       
12      8       3       
14      11      7       2       
15      13      10      6       1       

Logic:
1. Look at the last (rightmost) number in every row: `5` on row 1, `4` on row 2, `3` on row 3, `2` on row 4, `1` on row 5. Ask yourself: if a row starts at `5` (or `4`, `3`, `2`, `1`) and moves left, how do the numbers increase (`5 -> 9 -> 12 -> 14 -> 15`)?
2. Check the jumps from right to left along row 5 (`1 -> 2 -> 6 -> 10 -> 13 -> 15`—Wait: row 5 is `15 13 10 6 1`, so going left from `1` adds `+5`, then `+4`, `+3`, `+2`). Notice that adding `+5, +4, +3, +2` is the reverse of subtracting `2, 3, 4, 5` as you go right (`15 -> 13 -> 10 -> 6 -> 1`).
3. Decide whether you want to start from the row's base value (`5, 4, 3, 2, 1` or `15` minus an offset) and step by `k` (starting at `N - 1` and decreasing `k--`), then figure out how to compute or track each row's starting number cleanly.
*/

public class Example03 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = N; i >= 1; i--) {
            int c = i;
            int step = N;
            for (int j = i; j <= N; j++) {
                System.out.print(c + "\t");
                c = c + step;
                step--;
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
            int c = i;
            int step = N;
            int j = i;

            while (j <= N) {
                System.out.print(c + "\t");
                c = c + step;
                step--;
                j++;
            }

            System.out.println();
            i--;
        }
*/