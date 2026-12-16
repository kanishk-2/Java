/*
Topic: Diagonal / Column-Stepped Number Triangles
Example04.
Question: How do you print a 5-row right triangle where the first column counts down from 11 to 1, and each step right across a row adds increasing amounts?
Output:
11      
7       12      
4       8       13      
2       5       9       14      
1       3       6       10      15      

Logic:
1. Notice how the rightmost number in each row goes `11, 12, 13, 14, 15`, while the leftmost number in each row goes `11, 7, 4, 2, 1`. Think about how a single row can start at a smaller number on the left and climb up to `11..15` on the right.
2. Trace a row from left to right—say row 4 (`2 -> 5 -> 9 -> 14`): the jumps are `+3`, `+4`, `+5`. Notice that the step size *grows* as you move right across the row, and that the last number of row `r` (where `r` goes 1 to 5) is `10 + r` (`11, 12, 13, 14, 15`).
3. Ask yourself: if you know a row's starting value (or its ending value), how do you set up the inner loop so it steps forward across the exact number of items in that row?
*/

public class Example04 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt = ((N * (N - 1)) / 2) + 1;

        for (int i = N; i >= 1; i--) {
            int c = cnt;
            for (int j = i; j <= N; j++) {
                System.out.print(c + "\t");
                c = c + j + 1;
            }
            System.out.println();
            cnt = cnt - (i - 1);
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt = ((N * (N - 1)) / 2) + 1;
        int i = N;

        while (i >= 1) {
            int c = cnt;
            int j = i;

            while (j <= N) {
                System.out.print(c + "\t");
                c = c + j + 1;
                j++;
            }

            System.out.println();
            cnt = cnt - (i - 1);
            i--;
        }
*/