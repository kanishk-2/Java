/*
Question: Write a Java program to find the sum of all odd numbers between 1 to n.
Output:
Odd Sum = <total>

Logic:
1. Prompt the user for upper bound n.
2. Accumulate only integers where i % 2 != 0 across [1, n].
3. Store the running total in long to avoid overflow for larger n.
*/

import java.util.Scanner;

public class SumOddNumbers {
    public static void main(String[] args) {

        // using for loop
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        long sum = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                sum += i;
            }
        }
        System.out.println("Odd Sum = " + sum);
        sc.close();
    }
}

/*
        // using while loop
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        long sum = 0;
        int i = 1;

        while (i <= n) {
            if (i % 2 != 0) {
                sum += i;
            }
            i++;
        }
        System.out.println("Odd Sum = " + sum);
        sc.close();
*/
