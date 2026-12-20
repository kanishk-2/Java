/*
Question: How do you print a symmetric hourglass-style side-triangle of (2 * N - 1) rows starting from 5 down to 54321 and returning to 5?
Output:
5
54
543
5432
54321
5432
543
54
5

Logic:
1. Every row begins at the fixed maximum N (5) and steps downward, so the only thing that changes per row is how far down j is allowed to stop.
2. For the upper half, the stopping bound moves lower as i grows (`N - i + 1` gives 5, 4, 3, 2, 1); for the lower half, ask yourself how `(i - N + 1)` raises the floor back up to 5.
3. Keeping the inner loop decreasing (`j--`) while shifting its lower bound controls both growth and shrinkage cleanly.
*/

public class Example08 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i < 2 * N; i++) {
            if (i <= N) {
                for (int j = N; j >= (N - i + 1); j--) {
                    System.out.print(j);
                }
            } else {
                for (int j = N; j >= (i - N + 1); j--) {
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

        while (i < 2 * N) {
            if (i <= N) {
                int j = N;
                while (j >= (N - i + 1)) {
                    System.out.print(j);
                    j--;
                }
            } else {
                int j = N;
                while (j >= (i - N + 1)) {
                    System.out.print(j);
                    j--;
                }
            }
            System.out.println();
            i++;
        }
*/