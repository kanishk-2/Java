/*
Question: Write a Java program to print all odd numbers between 1 to 100.
Output:
1 3 5 7 ... 97 99

Logic:
1. Fixed range [1, 100] means no user input is required.
2. Filter with i % 2 != 0 so only odd integers are printed.
3. Separate numbers with spaces on a single line.
*/

public class OddNumbers1To100 {
    public static void main(String[] args) {

        // using for loop
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
    }
}

/*
        // using while loop
        int i = 1;

        while (i <= 100) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
            i++;
        }
*/
