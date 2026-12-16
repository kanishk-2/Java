/*
Topic: Diagonal / Column-Stepped Number Triangles
Example05.
Question: How do you print a 5-row right triangle where the first column counts down from 15 to 1, and each step right across a row adds increasing amounts?
Output:
15      
10      14      
6       9       13      
3       5       8       12      
1       2       4       7       11      

Logic:
1. Look at the rightmost number of each row (`15, 14, 13, 12, 11`) versus the leftmost number of each row (`15, 10, 6, 3, 1`). Compare this with Example04: what changed about the starting total, and what changed about how each row's base moves from row to row?
2. Check the jumps across row 5 from left to right (`1 -> 2 -> 4 -> 7 -> 11`): the additions are `+1`, `+2`, `+3`, `+4`. Notice how each step increases by 1 as you move right.
3. Ask yourself: how does the row's starting value decrease from row 1 to row 5 (`15 -> 10 -> 6 -> 3 -> 1`), and how can the inner loop variable help control the growing step size?
*/

public class Example05 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt = N * (N + 1) / 2;

        for (int i = N; i >= 1; i--) {
            int c = cnt;
            for (int j = i; j <= N; j++) {
                System.out.print(c + "\t");
                c = c + j;
            }
            System.out.println();
            cnt = cnt - i;
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt = N * (N + 1) / 2;
        int i = N;

        while (i >= 1) {
            int c = cnt;
            int j = i;

            while (j <= N) {
                System.out.print(c + "\t");
                c = c + j;
                j++;
            }

            System.out.println();
            cnt = cnt - i;
            i--;
        }
*/