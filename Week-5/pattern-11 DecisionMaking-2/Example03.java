/*
Question: How do you print a left-aligned star hourglass/diamond-half (arrow) pattern that grows from 1 to 5 stars and then shrinks back from 4 to 1 star?
Output:
*
**
***
****
*****
****
***
**
*

Logic:
1. Treat the shape as two separate triangle phases stacked vertically rather than one formula: an ascending phase (1 up to N) and a descending phase (N - 1 down to 1).
2. Notice that the peak row (N stars) belongs only once, so the second phase starts one row below N to avoid duplicating the widest line.
3. Each phase prints row-length stars on a line and ends with a newline before advancing to the next row.
*/

public class Example03 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;

        // Upper Triangle
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Lower Triangle
        for (int i = N - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int i = 1;

        // Upper Triangle
        while (i <= N) {
            int j = 1;
            while (j <= i) {
                System.out.print("*");
                j++;
            }
            System.out.println();
            i++;
        }

        // Lower Triangle
        i = N - 1;
        while (i >= 1) {
            int j = 1;
            while (j <= i) {
                System.out.print("*");
                j++;
            }
            System.out.println();
            i--;
        }
*/