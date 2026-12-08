/*
Q3.
Question: How do you print a 5-row right-angled triangle where row i has i ascending numbers starting from a decreasing row base (15; 13 14; 10 11 12; 6 7 8 9; 1 2 3 4 5)?
Output:
15      
13      14      
10      11      12      
6       7       8       9       
1       2       3       4       5       

Logic:
1. Work backward from the total count of elements in a 5-row triangle, which is N * (N + 1) / 2 = 15. Row 1 starts at 15 and has 1 number; as we move down to later rows, each row has i numbers that ascend by 1 (`c++`) within the row.
2. Look at how the starting value of each row drops: row 1 starts at 15, row 2 starts at 13 (drop of 2), row 3 starts at 10 (drop of 3), row 4 starts at 6 (drop of 4), and row 5 starts at 1 (drop of 5).
3. After printing row i (which has i elements), subtracting `(i + 1)` from the row base `cnt` sets up the exact starting number for the next row.
*/

public class Example03 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt = N * (N + 1) / 2;

        for (int i = 1; i <= N; i++) {
            int c = cnt;
            for (int j = 1; j <= i; j++) {
                System.out.print(c + "\t");
                c++;
            }
            System.out.println();
            cnt = cnt - i - 1;
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt = N * (N + 1) / 2;
        int i = 1;

        while (i <= N) {
            int c = cnt;
            int j = 1;

            while (j <= i) {
                System.out.print(c + "\t");
                c++;
                j++;
            }

            System.out.println();
            cnt = cnt - i - 1;
            i++;
        }
*/
