/*
Question: How do you print a 5x5 number grid where row i (1 to 5) starts with i repeated (N - i + 1) times and then counts down by 1 to 1?
Output:
11111
22221
33321
44321
54321

Logic:
1. Look at each row from left to right as `j` scans backward from `N` (`5`) down to `1`: on row `i`, the value starts at `i` and stays equal to `i` while `j > i`, then switches to `j` (`4, 3, 2, 1`) once `j <= i`.
2. Check row 3 (`i = 3`) with `j` going `5, 4, 3, 2, 1`: when `j` is `5` and `4` (`j > 3`), it prints `3`; once `j` reaches `3, 2, 1` (`j <= 3`), it prints `3, 2, 1`. Ask yourself why comparing column index `j` against row index `i` creates that exact split point.
3. Combine that conditional (`j > i ? i : j`) inside the inner loop so each row transitions smoothly from repeating `i` to counting down `j`.
*/

public class Example10 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i <= N; i++) {
            for (int j = N; j >= 1; j--) {
                if (j > i) {
                    System.out.print(i);
                } else {
                    System.out.print(j);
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
            int j = N;
            while (j >= 1) {
                if (j > i) {
                    System.out.print(i);
                } else {
                    System.out.print(j);
                }
                j--;
            }
            System.out.println();
            i++;
        }
*/