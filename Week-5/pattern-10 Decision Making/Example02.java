/*
Question: How do you print a 5x5 checkerboard-style grid of '1's and '0's where adjacent positions horizontally and vertically alternate?
Output:
10101
01010
10101
01010
10101

Logic:
1. Picture a 5x5 grid indexed by row `i` (1 to 5) and column `j` (1 to 5). Think about what happens to the sum `i + j` whenever you move one step right (`j + 1`) or one step down (`i + 1`): the sum changes by 1 every single step.
2. Because `i + j` alternates between even and odd at every neighbor position, checking `(i + j) % 2 == 0` naturally alternates two values (`1` and `0`) across both rows and columns.
3. Decide which value appears at `(1, 1)` where `i + j = 2` (even), assign `"1"` to even sums and `"0"` to odd sums, and end each row with a newline.
*/

public class Example02 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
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
            int j = 1;
            while (j <= N) {
                if ((i + j) % 2 == 0) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
                j++;
            }
            System.out.println();
            i++;
        }
*/