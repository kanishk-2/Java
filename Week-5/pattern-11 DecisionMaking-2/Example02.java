/*
Question: How do you print the same 54321-to-11111 grid by splitting each row into a repeated-digit prefix and a descending suffix instead of using an if/else grid check?
Output:
54321
44321
33321
22221
11111

Logic:
1. Break every row into two consecutive segments: first a block of identical digits i, and immediately after it a countdown from (i - 1) down to 1.
2. Ask yourself how many copies of i appear on row i (for i = 5 there is 1 five; for i = 1 there are 5 ones), and how the remaining tail decreases without printing 0.
3. Using two sequential inner loops per row—one for the prefix and one for the suffix—achieves the exact same result without branching on every cell.
*/

public class Example02 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = N; i >= 1; i--) {
            for (int j = i; j <= N; j++) {
                System.out.print(i);
            }
            for (int j = i; j > 1; j--) {
                System.out.print(j - 1);
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int i = N;

        while (i >= 1) {
            int j = i;
            while (j <= N) {
                System.out.print(i);
                j++;
            }

            j = i;
            while (j > 1) {
                System.out.print(j - 1);
                j--;
            }

            System.out.println();
            i--;
        }
*/