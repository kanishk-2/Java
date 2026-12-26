/*
Question: Print the vertical mirror of Example04 of height N (N = 5), starting
with narrow wings (5  5) at the top and widening to 123454321 at the bottom.

Expected Output:
5       5
45     54
345   543
2345 5432
123454321
*/
public class Example04 {
    public static void main(String[] args) {
        int N = 5;

        for (int i = N; i >= 1; i--) {
            if (i == 1) { // Fixed from (i == N) so the wide row is at the bottom
                for (int j = 1; j <= N; j++) {
                    System.out.print(j);
                }
                for (int j = N - 1; j >= 1; j--) {
                    System.out.print(j);
                }
            } else {
                for (int j = i; j <= N; j++) {
                    System.out.print(j);
                }
                for (int sp = 1; sp <= 2 * i - 3; sp++) {
                    System.out.print(" ");
                }
                for (int j = N; j >= i; j--) {
                    System.out.print(j);
                }
            }
            System.out.println();
        }

        /*
        Equivalent while-loop version:
        int i = N;
        while (i >= 1) {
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
                int j = i;
                while (j <= N) {
                    System.out.print(j);
                    j++;
                }
                int sp = 1;
                while (sp <= 2 * i - 3) {
                    System.out.print(" ");
                    sp++;
                }
                int k = N;
                while (k >= i) {
                    System.out.print(k);
                    k--;
                }
            }
            System.out.println();
            i--;
        }
        */
    }
}