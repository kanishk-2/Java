/*
Question: How do you print a single-loop symmetric heart-symbol side-triangle pattern of (2 * N - 1) rows that grows to N symbols and then shrinks back to 1?
Output:
❤
❤❤
❤❤❤
❤❤❤❤
❤❤❤❤❤
❤❤❤❤
❤❤❤
❤❤
❤

Logic:
1. Instead of writing two separate loops like Example03, combine both halves into a single row sweep from 1 up to (2 * N - 1) and decide the row length based on whether you are at/before the peak N or past it.
2. Check the mirror symmetry around N: row (N + 1) needs (N - 1) symbols, row (N + 2) needs (N - 2), and so on down to 1 symbol.
3. Print the Unicode heart character ("\u2764") inside the active inner loop and finish every row with a newline.
*/

public class Example04 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i < 2 * N; i++) {
            if (i <= N) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("\u2764");
                }
            } else {
                for (int j = i; j < 2 * N; j++) {
                    System.out.print("\u2764");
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

        while (i < 2 * N) {
            if (i <= N) {
                int j = 1;
                while (j <= i) {
                    System.out.print("\u2764");
                    j++;
                }
            } else {
                int j = i;
                while (j < 2 * N) {
                    System.out.print("\u2764");
                    j++;
                }
            }
            System.out.println();
            i++;
        }
*/