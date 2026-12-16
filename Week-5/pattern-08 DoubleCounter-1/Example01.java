/*
Topic: Diagonal / Column-Stepped Number Triangles
Example01.
Question: How do you print a 5-row right triangle starting at 11 on row 1, where each row's first number rises by 1 (11 to 15) and each step to the right within a row drops by a decreasing amount (5, 4, 3, 2)?
Output:
11      
12      7       
13      8       4       
14      9       5       2       
15      10      6       3       1       

Logic:
1. Notice how numbers 1 through 15 fill the triangle diagonally from bottom-right toward top-left: the last column ends at 1, the column before it ends at 2, and so on up to the first column starting at 11. Ask yourself: if the 5-row triangle holds 15 numbers total, where does the first row's starting value sit relative to that total?
2. Look at the first column from top to bottom (`11, 12, 13, 14, 15`): it increases by 1 each row. Now look across any row from left to right (for example, `14 -> 9 -> 5 -> 2`): the jumps get smaller by 1 each column (`-5`, then `-4`, then `-3`). Think about what loop variable can naturally supply those decreasing step sizes across a row.
3. Also check the snippet's `N` value: the output shown has 5 rows (so `N = 5` gives 11 at the top-left), whereas `N = 8` would start at a different value (`29`).
*/

public class Example01 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt = N * (N + 1) / 2 - (N - 1);

        for (int i = N; i >= 1; i--) {
            int c = cnt;
            for (int j = N; j >= i; j--) {
                System.out.print(c + "\t");
                c = c - j;
            }
            cnt++;
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt = N * (N + 1) / 2 - (N - 1);
        int i = N;

        while (i >= 1) {
            int c = cnt;
            int j = N;

            while (j >= i) {
                System.out.print(c + "\t");
                c = c - j;
                j--;
            }

            cnt++;
            System.out.println();
            i--;
        }
*/