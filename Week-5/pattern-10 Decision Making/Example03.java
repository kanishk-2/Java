/*
Question: How do you print a 5x5 grid where columns 1, 3, and 5 (the first, middle, and last columns) contain '1' and all other columns contain '0' on every row?
Output:
10101
10101
10101
10101
10101

Logic:
1. Look across any single row first: positions 1, 3, and 5 are `'1'` while positions 2 and 4 are `'0'`. Ask yourself whether the row number `i` changes this pattern or if it depends purely on column position `j`.
2. Since every row repeats the exact same column pattern (`1, 0, 1, 0, 1`), a decision condition based on `j` (`j == 1 || j == 3 || j == N`) selects those exact columns regardless of which row `i` you are on.
3. Print `"1"` when `j` matches those column positions and `"0"` otherwise, then move to the next line at the end of each row.
*/

public class Example03 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if (j == 1 || j == 3 || j == N) {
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
                if (j == 1 || j == 3 || j == N) {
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