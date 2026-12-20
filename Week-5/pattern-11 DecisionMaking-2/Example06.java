/*
Question: How do you print a symmetric descending-to-1 side-triangle of (2 * N - 1) rows that grows from 1 to 54321 and shrinks back to 1?
Output:
1
21
321
4321
54321
4321
321
21
1

Logic:
1. Treat the 9 rows as a single sweep from 1 to (2 * N - 1) with a mirror split at N so the upper half grows and the lower half shrinks without repeating the peak row.
2. On any row, each line counts backward from its active length down to 1; ask yourself how to express the lower half's length in terms of N and i so 6 -> 4, 7 -> 3, 8 -> 2, and 9 -> 1.
3. Printing j inside the descending inner loop produces the exact countdown on every row before moving to the next line.
*/

public class Example06 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i < 2 * N; i++) {
            if (i <= N) {
                for (int j = i; j >= 1; j--) {
                    System.out.print(j);
                }
            } else {
                for (int j = (2 * N - i); j >= 1; j--) {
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
                int j = i;
                while (j >= 1) {
                    System.out.print(j);
                    j--;
                }
            } else {
                int j = (2 * N - i);
                while (j >= 1) {
                    System.out.print(j);
                    j--;
                }
            }
            System.out.println();
            i++;
        }
*/