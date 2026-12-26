/*
Question: Print a hollow pyramid of height N (N = 5) whose first row is
123454321 and whose remaining rows start at i, rise to N, leave a gap, and
descend from N back to i.

Expected Output:
123454321
2345 5432
345   543
45     54
5       5
*/
public class Example03 {
    public static void main(String[] args) {
        int N = 5;

        for (int i = 1; i <= N; i++) {
            if (i == 1) {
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
            i++;
        }
        */
    }
}