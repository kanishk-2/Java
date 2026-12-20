/*
Question: How do you print a 5x5 number grid where row i (from 5 down to 1) starts with i repeated (N - i + 1) times and then finishes counting down to 1?
Output:
54321
44321
33321
22221
11111

Logic:
1. Notice that this is the mirror/reverse-row version of the earlier 11111..54321 grid: row 1 (i = 5) is 54321, and row 5 (i = 1) is 11111.
2. As you scan columns j from N (5) down to 1 on row i, ask yourself when the cell should hold the capped row digit i versus the column index j itself.
3. Comparing i > j picks the smaller/descending column index j on the right tail and keeps i on the left, then a newline ends each row.
*/

public class Example01 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = N; i >= 1; i--) {
            for (int j = N; j >= 1; j--) {
                if (i > j) {
                    System.out.print(j);
                } else {
                    System.out.print(i);
                }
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
            int j = N;
            while (j >= 1) {
                if (i > j) {
                    System.out.print(j);
                } else {
                    System.out.print(i);
                }
                j--;
            }
            System.out.println();
            i--;
        }
*/