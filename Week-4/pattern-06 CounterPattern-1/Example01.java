/*
Question: How do you print a right-angled number triangle of 5 rows where numbers increase continuously starting from 1 (Floyd's triangle style) with clean column spacing?
Output:
1   
2   3   
4   5   6   
7   8   9   10  
11  12  13  14  15  

Logic:
1. Notice that the triangle has 5 rows, and row 1 has 1 number, row 2 has 2 numbers, row 3 has 3 numbers, and so on up to 5 numbers on row 5. So the row-to-row count grows from 1 up to the target row count.
2. Unlike earlier patterns where every row restarted from 1 or a fixed number, the printed numbers here never reset—each new value continues right after the previous one (`1, 2, 3, 4, 5, 6...`). That means we need a separate counter variable (`cnt`) initialized outside the loops so it keeps its running value across rows.
3. Because multi-digit numbers (`10`, `11`, ..., `15`) would misalign columns if printed side-by-side without fixed width, formatting each number in a left-aligned 4-character slot (`"%-4d"`) keeps every column neat and even. (Note: in the snippet provided, `N = 10` is written, though setting `N = 5` matches the 5-row output shown.)
*/

class Example01 {

    public static void main(String[] args) {

        // using for loop
        int N = 5;
        int cnt = 1;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%-4d", cnt);
                cnt++;
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int cnt = 1;
        int i = 1;

        while (i <= N) {
            int j = 1;
            while (j <= i) {
                System.out.printf("%-4d", cnt);
                cnt++;
                j++;
            }
            System.out.println();
            i++;
        }
*/
