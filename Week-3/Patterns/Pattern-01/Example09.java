/*
Example09. Sequential Number Grid (1 to 25)
Question: How do you print numbers from 1 to 25 
in a left-aligned 5x5 grid using cnt?

Output:
1   2   3   4   5   
6   7   8   9   10  
11  12  13  14  15  
16  17  18  19  20  
21  22  23  24  25 

Logic: Start cnt at 1 and use nested loops i (1 to 5) and j (1 to 5), 
formatting cnt with printf("%-4d", cnt) and incrementing cnt after each print.
*/

public class Example09 {
    public static void main(String[] args) {

        // using for loop
        int cnt = 1;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%-4d", cnt);
                cnt++;
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int cnt = 1;
        int i = 1;

        while (i <= 5) {
            int j = 1;
            while (j <= 5) {
                System.out.printf("%-4d", cnt);
                cnt++;
                j++;
            }
            System.out.println();
            i++;
        }
*/
