/*
Question: How do you print all numbers from 1 to 100 on one line, then all even numbers from 1 to 100 on the next line, and then all odd numbers from 1 to 100 on the third line?
Output:
1 2 3 ... 99 100 
2 4 6 ... 98 100 
1 3 5 ... 97 99 

Logic:
1. This task has three independent output lines over the range 1 to 100, so each line can be handled as its own pass from 1 to 100 rather than forcing everything into one branch.
2. Ask yourself how parity (even vs. odd) is tested in Java: dividing by 2 and checking the remainder (`% 2`) tells you whether a number is divisible by 2 (`0`) or leaves a remainder of `1`.
3. Keep numbers on the same line with space separation while sweeping `1` to `100`, and emit a newline once a full pass finishes before starting the next pass.
*/

public class Example01 {

    public static void main(String[] args) {

        // using for loop
        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 1) {
                System.out.print(i + " ");
            }
        }
    }
}

/*
        // using while loop
        int i = 1;
        while (i <= 100) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        i = 1;
        while (i <= 100) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
            i++;
        }
        System.out.println();

        i = 1;
        while (i <= 100) {
            if (i % 2 == 1) {
                System.out.print(i + " ");
            }
            i++;
        }
*/