/*
Q2.
Question: How do you print the same descending per-row triangle (1; 3 2; 6 5 4; 10 9 8 7; 15 14 13 12 11) by computing each row's starting number directly with a formula?
Output:
1       
3       2       
6       5       4       
10      9       8       7       
15      14      13      12      11      

Logic:
1. Instead of carrying a running counter from one row to the next, notice that the first (largest) number on row i is always the sum of the first i natural numbers: i * (i + 1) / 2 (giving 1, 3, 6, 10, 15 for rows 1 through 5).
2. Because row i has i numbers counting downward by 1 from that starting value, we can compute `c = (i * (i + 1)) / 2` fresh at the start of each row and step `c` down by 1 across i repetitions.
3. Using a formula eliminates cross-row state updates while producing the exact same values and tab-separated layout.
*/

public class Example02 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i <= N; i++) {
            int c = (i * (i + 1)) / 2;
            for (int j = i; j >= 1; j--) {
                System.out.print(c + "\t");
                c--;
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int i = 1;

        while (i <= N) {
            int c = (i * (i + 1)) / 2;
            int j = i;

            while (j >= 1) {
                System.out.print(c + "\t");
                c--;
                j--;
            }

            System.out.println();
            i++;
        }
*/
