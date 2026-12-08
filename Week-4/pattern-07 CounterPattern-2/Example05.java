/*
Q5.
Question: How do you print a 5-row triangle starting at 15 on row 1 and stepping across columns by subtracting decreasing amounts (4, 3, 2, 1) while starting each new row one less than the previous row's start?
Output:
15      
14      10      
13      9       6       
12      8       5       3       
11      7       4       2       1       

Logic:
1. Mirror the column-wise structure of Q4 starting from the maximum value `N * (N + 1) / 2 = 15`. Row starts begin at 15 and step down by 1 each row (`15, 14, 13, 12, 11`).
2. Using `i` from `N` down to `1` and `j` from `N` down to `i` again gives 1, 2, 3, 4, and 5 elements across the five rows.
3. Within a row, subtracting `(j - 1)` from `c` steps down by 4, then 3, then 2, then 1 across columns, while `cnt--` prepares the next row's starting number.
*/

public class Example05 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt = (N) * (N + 1) / 2;

        for (int i = N; i >= 1; i--) {
            int c = cnt;
            for (int j = N; j >= i; j--) {
                System.out.print(c + "\t");
                c = c - (j - 1);
            }
            System.out.println();
            cnt--;
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt = (N) * (N + 1) / 2;
        int i = N;

        while (i >= 1) {
            int c = cnt;
            int j = N;

            while (j >= i) {
                System.out.print(c + "\t");
                c = c - (j - 1);
                j--;
            }

            System.out.println();
            cnt--;
            i--;
        }
*/
