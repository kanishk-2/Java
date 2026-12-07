/*
Example01. Right-Aligned Growing Repeating Digit Triangle (1 to 55555)
Question: How do you print a right-aligned triangle where row i (from 1 to 5) 
has leading spaces followed by digit i repeated i times?
Output:
    1
   22
  333
 4444
55555
Logic: Run outer loop i from 1 to N (5), 
print spaces while sp < 5 (4 down to 0 spaces), then print i repeated i times using j, and move to the next line.
*/

public class Example01 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
            for (int sp = i; sp < 5; sp++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int i = 1;

        while (i <= N) {
            int sp = i;
            while (sp < 5) {
                System.out.print(" ");
                sp++;
            }

            int j = 1;
            while (j <= i) {
                System.out.print(i);
                j++;
            }

            System.out.println();
            i++;
        }
*/
