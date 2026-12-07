/*
Question: How do you print a right-angled triangle of 5 rows where numbers decrease continuously down to 1 (starting from 15) with even column spacing?
Output:
15  
14  13  
12  11  10  
9   8   7   6   
5   4   3   2   1   

Logic:
1. Work backward from the end of the triangle: the pattern has 5 rows with 1, 2, 3, 4, and 5 numbers respectively, so the total count of numbers printed is 1 + 2 + 3 + 4 + 5 = 15 (which equals `N * (N + 1) / 2` for `N = 5`).
2. Since the numbers count down from the highest value to 1 without resetting per row, the starting value must be that total sum (`15`), and it should decrease by 1 after every number printed (`15, 14, 13...` down to `1`).
3. Keep the growing triangular shape across rows (1 item on row 1 up to 5 items on row 5) while using left-aligned fixed-width formatting (`"%-4d"`) so two-digit and single-digit numbers line up cleanly in columns.
*/

class Example02 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int sum = 0;
        for (int i = 1; i <= N; i++) {
            sum = sum + i;
        }
        int cnt = sum;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%-4d", cnt);
                cnt--;
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int sum = 0;
        int i = 1;

        while (i <= N) {
            sum = sum + i;
            i++;
        }

        int cnt = sum;
        i = 1;

        while (i <= N) {
            int j = 1;
            while (j <= i) {
                System.out.printf("%-4d", cnt);
                cnt--;
                j++;
            }
            System.out.println();
            i++;
        }
*/
