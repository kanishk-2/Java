/*
Topic: Double-Counter Character Pair Patterns
Example02.
Question: How do you print a right-aligned growing triangle of two-uppercase-letter pairs (1 pair on row 1 up to 5 pairs on row 5) using tab indentation, where the first letter of each pair decreases and the second letter increases across columns?
Output:
                                EO      
                        IJ      DN      
                LF      HI      CM      
        NC      KE      GH      BL      
OA      MB      JD      FG      AK      

Logic:
1. Notice the right-aligned shape: row 1 has 4 leading tabs and 1 pair (`EO`), row 2 has 3 leading tabs and 2 pairs (`IJ DN`), and row 5 has 0 leading tabs and 5 pairs (`OA MB JD FG AK`). Ask yourself how a space/tab loop and a growing pair loop work together when `i1` counts down from `N` to `1`.
2. Both characters in every pair use uppercase letters (`c + 64`), so focus on how their underlying numbers behave separately: look at the second letter across row 5 (`A -> B -> D -> F -> K` in numeric positions `1, 2, 4, 6, 11`) versus the first letter (`O -> M -> J -> G -> A` in numeric positions `15, 13, 10, 7, 1`).
3. Ask yourself: when `j1` runs from `i1` up to `N` inside a row, how do `c1` and `c2` step across columns (`c1 = c1 + j1` and `c2 = c2 - (j1 + 1)`), and how do `cnt1` and `cnt2` adjust at the end of each row so the next row's rightmost/starting pair lands in place?
*/

public class Example02 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt1 = (N * (N + 1)) / 2;
        int cnt2 = N;

        for (int i1 = N; i1 >= 1; i1--) {
            for (int sp = 1; sp < i1; sp++) {
                System.out.print("\t");
            }

            int c1 = cnt1;
            int c2 = cnt2;

            for (int j1 = i1; j1 <= N; j1++) {
                System.out.print((char) (c2 + 64));
                System.out.print((char) (c1 + 64) + "\t");
                c1 = c1 + j1;
                c2 = c2 - (j1 + 1);
            }
            cnt1 = cnt1 - i1;
            cnt2 = cnt2 + (i1 - 1);
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt1 = (N * (N + 1)) / 2;
        int cnt2 = N;
        int i1 = N;

        while (i1 >= 1) {
            int sp = 1;
            while (sp < i1) {
                System.out.print("\t");
                sp++;
            }

            int c1 = cnt1;
            int c2 = cnt2;
            int j1 = i1;

            while (j1 <= N) {
                System.out.print((char) (c2 + 64));
                System.out.print((char) (c1 + 64) + "\t");
                c1 = c1 + j1;
                c2 = c2 - (j1 + 1);
                j1++;
            }

            cnt1 = cnt1 - i1;
            cnt2 = cnt2 + (i1 - 1);
            System.out.println();
            i1--;
        }
*/