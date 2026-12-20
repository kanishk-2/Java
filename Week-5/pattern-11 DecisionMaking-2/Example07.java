/*
Question: How do you print a symmetric ascending-from-1 side-triangle of (2 * N - 1) rows that grows from 1 to 12345 and shrinks back to 1?
Output:
1
12
123
1234
12345
1234
123
12
1

Logic:
1. Keep the same (2 * N - 1) mirrored row structure as Example06, where rows up to N expand and rows past N contract symmetrically.
2. Instead of counting backward from the row length, each row starts at 1 and climbs up to the mirrored length (`i` on top, `2 * N - i` on bottom).
3. Printing j inside the ascending inner loop builds each prefix before starting a new line.
*/

public class Example07 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        for (int i = 1; i < 2 * N; i++) {
            if (i <= N) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(j);
                }
            } else {
                for (int j = 1; j <= (2 * N) - i; j++) {
                    System.out.print(j);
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
                    System.out.print(j);
                    j++;
                }
            } else {
                int j = 1;
                while (j <= (2 * N) - i) {
                    System.out.print(j);
                    j++;
                }
            }
            System.out.println();
            i++;
        }
*/