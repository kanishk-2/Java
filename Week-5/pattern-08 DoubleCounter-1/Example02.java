/*
Topic: Diagonal / Column-Stepped Number Triangles
Example02.
Question: How do you print a 5-row right triangle starting at 1 on row 1, where each row starts at a rising value (1, 6, 10, 13, 15) and steps across columns by decreasing amounts?
Output:
1       
6       2       
10      7       3       
13      11      8       4       
15      14      12      9       5       

Logic:
1. Trace the numbers 1 to 15 on the grid: `1` is at row 1 col 1, `2` is row 2 col 2, `3` is row 3 col 3, `4` is row 4 col 4, `5` is row 5 col 5, and then `6, 7, 8, 9` fill the next diagonal upward/leftward. Think about how each column's values relate to one another.
2. Within a single row (for example, `13 -> 11 -> 8 -> 4`), notice the differences: `-2`, `-3`, `-4`. How can you tie a decreasing subtraction to a variable that steps through the columns of that row?
3. Look at the starting value of each row (`1, 6, 10, 13, 15`): the gap from one row's start to the next shrinks by 1 (`+5`, then `+4`, `+3`, `+2`). Think about how the row index itself changes from row to row so that gap shrinks naturally.
*/

public class Example02 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt = 1;

        for (int i = N; i >= 1; i--) {
            int c = cnt;
            for (int j = i; j <= N; j++) {
                System.out.print(c + "\t");
                c = c - j;
            }
            System.out.println();
            cnt = cnt + i;
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt = 1;
        int i = N;

        while (i >= 1) {
            int c = cnt;
            int j = i;

            while (j <= N) {
                System.out.print(c + "\t");
                c = c - j;
                j++;
            }

            System.out.println();
            cnt = cnt + i;
            i--;
        }
*/