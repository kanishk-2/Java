/*
Question: Print a hollow pyramid of height N (N = 5) where each row starts from 1,
peaks at (N - i + 1), has a growing center gap, and mirrors back down to 1.

Expected Output:
123454321
1234 4321
123   321
12     21
1       1
*/
public class Example02 {
    public static void main(String[] args) {
        int N = 5; // Fixed from 9 so the top row is 123454321 with 5 rows

        for (int i = 1; i <= N; i++) {
            if (i == 1) {
                for (int j = 1; j <= N; j++) {
                    System.out.print(j);
                }
                for (int j = N - 1; j >= 1; j--) {
                    System.out.print(j);
                }
            } else {
                int limit = N - i + 1;
                for (int j = 1; j <= limit; j++) {
                    System.out.print(j);
                }
                for (int sp = 1; sp <= 2 * i - 3; sp++) {
                    System.out.print(" ");
                }
                for (int j = limit; j >= 1; j--) {
                    System.out.print(j);
                }
            }
            System.out.println();
        }

        /*
        Equivalent while-loop version:
        int i = 1;
        while (i <= N) {
            if (i == 1) {
                int j = 1;
                while (j <= N) {
                    System.out.print(j);
                    j++;
                }
                j = N - 1;
                while (j >= 1) {
                    System.out.print(j);
                    j--;
                }
            } else {
                int limit = N - i + 1;
                int j = 1;
                while (j <= limit) {
                    System.out.print(j);
                    j++;
                }
                int sp = 1;
                while (sp <= 2 * i - 3) {
                    System.out.print(" ");
                    sp++;
                }
                j = limit;
                while (j >= 1) {
                    System.out.print(j);
                    j--;
                }
            }
            System.out.println();
            i++;
        }
        */
    }
}