/*
Question: Print the forward shifted-start hollow pyramid followed by the
reverse-order block starting from N - 1 down to 1.

Expected Output:
123454321
2345 5432
345   543
45     54
5       5
45     54
345   543
2345 5432
123454321
*/
public class Example05 {

    public static void main(String[] args) {
        int N = 5;

        for (int i = 1; i <= N; i++) {
            if (i == 1) {
                for (int j = 1; j <= N; j++)
                    System.out.print(j);
                for (int j = N - 1; j >= 1; j--)
                    System.out.print(j);
            } else {
                for (int j = i; j <= N; j++)
                    System.out.print(j);
                for (int sp = 1; sp <= (2 * i) - 3; sp++)
                    System.out.print(" ");
                for (int j = N; j >= i; j--)
                    System.out.print(j);
            }
            System.out.println();
        }

        for (int i = N - 1; i >= 1; i--) {
            if (i == 1) {
                for (int j = 1; j <= N; j++)
                    System.out.print(j);
                for (int j = N - 1; j >= 1; j--)
                    System.out.print(j);
            } else {
                for (int j = i; j <= N; j++)
                    System.out.print(j);
                for (int sp = 1; sp <= (2 * (i)) - 3; sp++)
                    System.out.print(" ");

                for (int j = N; j >= i; j--)
                    System.out.print(j);
            }
            System.out.println();
        }

    }

}