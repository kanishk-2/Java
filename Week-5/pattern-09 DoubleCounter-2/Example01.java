/*
Topic: Double-Counter Character Pair Patterns
Example01.
Question: How do you print a shrinking 5-row triangle of two-letter pairs (uppercase first letter, lowercase second letter) separated by tabs, where the first character counts down by 1 per step and the second character jumps by growing row-index steps?
Output:
Ea      Da      Ca      Ba      Aa      
Ic      Hc      Gc      Fc      
Lf      Kf      Jf      
Nj      Mj      
Oo      

Logic:
1. Break each printed item into two independent character streams: an uppercase letter (using `64 + number`, where `1 -> 'A'`, `5 -> 'E'`, `15 -> 'O'`) and a lowercase letter (using `96 + number`, where `1 -> 'a'`, `15 -> 'o'`). Think about how converting a number into ASCII uppercase vs. lowercase works before deciding how each number changes.
2. Observe the row lengths: row 1 has 5 pairs, row 2 has 4 pairs, down to 1 pair on row 5. Ask yourself how two parallel loop variables (`i1` counting down from `N` to `1`, `i2` counting up from `1` to `N`) can keep track of row count while helping each stream advance at its own pace.
3. For the first character (`c1`), trace across a row (`E -> D -> C -> B -> A` on row 1) versus down the first column (`E -> I -> L -> N -> O`): within a row it steps back by 1 (`c1--`), while from one row's start to the next it jumps by `i1 - 1` (`+4`, `+3`, `+2`, `+1`). For the second character (`c2`), trace how a row's start jumps (`a -> c -> f -> j -> o`, differences `+2, +3, +4, +5`) and how `c2` updates across columns using `j2`.
*/

public class Example01 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt1 = N;
        int cnt2 = 1;

        for (int i1 = N, i2 = 1; i1 >= 1; i1--, i2++) {
            int c1 = cnt1;
            int c2 = cnt2;
            for (int j1 = 1, j2 = i2; j1 <= i1; j1++, j2++) {
                System.out.print((char) (c1 + 64));
                System.out.print((char) (c2 + 96) + "\t");
                c1--;
                c2 = c2 + j2;
            }
            System.out.println();
            cnt1 = cnt1 + i1 - 1;
            cnt2 = cnt2 + (i2 + 1);
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt1 = N;
        int cnt2 = 1;
        int i1 = N;
        int i2 = 1;

        while (i1 >= 1) {
            int c1 = cnt1;
            int c2 = cnt2;
            int j1 = 1;
            int j2 = i2;

            while (j1 <= i1) {
                System.out.print((char) (c1 + 64));
                System.out.print((char) (c2 + 96) + "\t");
                c1--;
                c2 = c2 + j2;
                j1++;
                j2++;
            }

            System.out.println();
            cnt1 = cnt1 + i1 - 1;
            cnt2 = cnt2 + (i2 + 1);
            i1--;
            i2++;
        }
*/