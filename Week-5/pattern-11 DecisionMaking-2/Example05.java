/*
Question: How do you print a symmetric number side-triangle of (2 * N - 1) rows where each row repeats its mirrored row index (1..5 then 4..1)?
Output:
1
22
333
4444
55555
4444
333
22
1

Logic:
1. Reuse the same (2 * N - 1) mirrored row structure from Example04 so row counts grow from 1 to N and shrink back down to 1.
2. For the second half (i > N), ask yourself how to map i back to its matching upper-half number (6 -> 4, 7 -> 3, 8 -> 2, 9 -> 1) instead of printing i directly.
3. Computing (2 * N - i) reflects i around N, giving both the digit to print and the repetition count for each lower row.
*/

public class Example05 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i < 2 * N; i++) {
            if (i <= N) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(i);
                }
            } else {
                for (int j = i; j < 2 * N; j++) {
                    System.out.print(2 * N - i);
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

        while (i < 2 * N) {
            if (i <= N) {
                int j = 1;
                while (j <= i) {
                    System.out.print(i);
                    j++;
                }
            } else {
                int j = i;
                while (j < 2 * N) {
                    System.out.print(2 * N - i);
                    j++;
                }
            }
            System.out.println();
            i++;
        }
*/