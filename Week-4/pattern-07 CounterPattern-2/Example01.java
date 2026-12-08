/*
Q1.
Question: How do you print a right-angled triangle of 5 rows where each row ends at its cumulative triangular number and counts backward by 1 for each item in the row?
Output:
1       
3       2       
6       5       4       
10      9       8       7       
15      14      13      12      11      

Logic:
1. Row k (1 to 5) contains k numbers and ends at the k-th triangular number (1, 3, 6, 10, 15). If we track where the next row's starting value begins, row 1 starts at 1, row 2 starts at 3 (1 + 2), row 3 starts at 6 (3 + 3), row 4 starts at 10 (6 + 4), and row 5 starts at 15 (10 + 5)—meaning after row i finishes, the next row's starting marker advances by (i + 1).
2. Within a single row, we need k values stepping down by 1 each time from that row's starting value. Copying the row starter into a temporary variable lets us print and decrement it k times without losing the base tracker for the next row.
3. Tab spacing ("\t") separates numbers cleanly across columns, and a newline ends each row.
*/

public class Example01 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt = 1;

        for (int i = 1; i <= N; i++) {
            int c = cnt;
            for (int j = i; j >= 1; j--) {
                System.out.print(c + "\t");
                c--;
            }
            System.out.println();
            cnt = cnt + i + 1;
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt = 1;
        int i = 1;

        while (i <= N) {
            int c = cnt;
            int j = i;

            while (j >= 1) {
                System.out.print(c + "\t");
                c--;
                j--;
            }

            System.out.println();
            cnt = cnt + i + 1;
            i++;
        }
*/
