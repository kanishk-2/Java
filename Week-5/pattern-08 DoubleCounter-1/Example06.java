/*
Topic: Right-Shifted Shrinking Number Triangle with Growing Column Steps
Example06.
Question: How do you print a 5-row triangle with tab indentation that shrinks from 5 items on row 1 to 1 item on row 5, where each step across a row adds increasing amounts?
Output:
1       2       4       7       11      
        3       5       8       12      
                6       9       13      
                        10      14      
                                15      

Logic:
1. Notice two things happening together: each row gets indented further right with tabs (`0` tabs on row 1 up to `4` tabs on row 5), and the number of printed values on a row shrinks from `5` down to `1`. Think about how the tab count and number count move in opposite directions as the row number increases.
2. Look at the numbers across row 1 (`1 -> 2 -> 4 -> 7 -> 11`): the jumps are `+1`, `+2`, `+3`, `+4`. Check row 2 (`3 -> 5 -> 8 -> 12`): the jumps are `+2`, `+3`, `+4`. How does the first jump in a row relate to which row you are on?
3. Also check how each row's starting number (`1, 3, 6, 10, 15`) advances after a row finishes: `+2`, then `+3`, `+4`, `+5`. Ask yourself how you can update the row's base value so it lands on the next row's first number.
*/

public class Example06 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt = 1;

        for (int i = 1; i <= N; i++) {
            int c = cnt;
            for (int sp = 1; sp < i; sp++) {
                System.out.print("\t");
            }
            for (int j = i; j <= N; j++) {
                System.out.print(c + "\t");
                c = c + j;
            }
            cnt = cnt + i + 1;
            System.out.println();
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
            int sp = 1;

            while (sp < i) {
                System.out.print("\t");
                sp++;
            }

            int j = i;
            while (j <= N) {
                System.out.print(c + "\t");
                c = c + j;
                j++;
            }

            cnt = cnt + i + 1;
            System.out.println();
            i++;
        }
*/