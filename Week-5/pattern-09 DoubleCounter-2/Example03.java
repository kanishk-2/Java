/*
Topic: Double-Counter Character Pair Patterns
Example03.
Question: How do you print a right-shifted shrinking triangle of symmetric two-uppercase-letter pairs (5 pairs on row 1 down to 1 pair on row 5) with increasing tab indentation?
Output:
AO      FM      JJ      MF      OA      
        BN      GK      KG      NB      
                CL      HH      LC      
                        DI      ID      
                                EE      

Logic:
1. Notice the symmetry in every row: on row 1 (`AO FM JJ MF OA`), the pairs mirror each other around the middle (`JJ`), on row 2 (`BN GK KG NB`) the outer and inner pairs mirror each other, and row 5 (`EE`) has a single pair. Ask yourself how the first letter and second letter move in opposite directions across a row (`A -> F -> J -> M -> O` vs. `O -> M -> J -> F -> A`).
2. Look at the numeric positions (`1..26` mapped via `+ 64`) of the first letter across row 1: `A(1) -> F(6) -> J(10) -> M(13) -> O(15)`, where the jumps are `+5, +4, +3, +2`. Meanwhile, the second letter starts at `O(15)` and steps down by those same amounts (`-5, -4, -3, -2`) to `A(1)`.
3. Think about how a single row's starting positions (`start1`, `start2`) advance from one row to the next (`A -> B -> C -> D -> E` for the first letter, and `O -> N -> L -> I -> E` for the second letter), and how a shrinking inner loop (`5, 4, 3, 2, 1` items) can step `step` from `N - 1` down to `1` while advancing one counter and retreating the other.
*/

public class Example03 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int rowStart1 = 1;  // 'A'
        int rowStart2 = 15; // 'O'
        int rowDrop2 = 1;

        for (int row = 1; row <= N; row++) {
            for (int sp = 1; sp < row; sp++) {
                System.out.print("\t");
            }

            int c1 = rowStart1;
            int c2 = rowStart2;
            int diff = N - 1;

            for (int col = row; col <= N; col++) {
                System.out.print((char) (c1 + 64));
                System.out.print((char) (c2 + 64) + "\t");
                c1 = c1 + diff;
                c2 = c2 - diff;
                diff--;
            }

            System.out.println();
            rowStart1++;
            rowStart2 = rowStart2 - rowDrop2;
            rowDrop2++;
        }
    }
}

/*
        // using while loop
        int N = 5;
        int rowStart1 = 1;  // 'A'
        int rowStart2 = 15; // 'O'
        int rowDrop2 = 1;
        int row = 1;

        while (row <= N) {
            int sp = 1;
            while (sp < row) {
                System.out.print("\t");
                sp++;
            }

            int c1 = rowStart1;
            int c2 = rowStart2;
            int diff = N - 1;
            int col = row;

            while (col <= N) {
                System.out.print((char) (c1 + 64));
                System.out.print((char) (c2 + 64) + "\t");
                c1 = c1 + diff;
                c2 = c2 - diff;
                diff--;
                col++;
            }

            System.out.println();
            rowStart1++;
            rowStart2 = rowStart2 - rowDrop2;
            rowDrop2++;
            row++;
        }
*/