/*
Question: Write a Java program to find the sum of all even numbers between 1 to n.
Output:
Even Sum = <total>

Logic:
1. Prompt the user for upper bound n.
2. Check i % 2 == 0 across [1, n] and add matching values into sum.
3. Print the total after the loop finishes.
*/

import java.util.Scanner;

public class SumEvenNumbers {
    public static void main(String[] args) {

        // using for loop
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        long sum = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        System.out.println("Even Sum = " + sum);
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
            if (i % 2 == 0) {
                sum += i;
            }
            i++;
        }
        System.out.println("Even Sum = " + sum);
        sc.close();
*/
