/*
Question: Write a Java program to print all even numbers between 1 to 100. - using while loop
Output:
2 4 6 8 ... 98 100

Logic:
1. Fixed range [1, 100] requires no user input.
2. Test i % 2 == 0 to output only even numbers.
3. Print space-separated values in order.
*/

public class EvenNumbers1To100 {
    public static void main(String[] args) {

        // using for loop (equivalent)
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}

/*
        // using while loop
        int i = 1;

        while (i <= 100) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
            i++;
        }
*/
