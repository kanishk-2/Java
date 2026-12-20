/*
Question: Write a Java program to find the sum of all natural numbers between 1 to n.
Output:
Sum = <total>

Logic:
1. Prompt the user for n.
2. Add every integer i from 1 to n into sum.
3. Output the accumulated sum once complete.
*/

import java.util.Scanner;

public class SumNaturalNumbers {
    public static void main(String[] args) {

        // using for loop
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        long sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("Sum = " + sum);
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
            sum += i;
            i++;
        }
        System.out.println("Sum = " + sum);
        sc.close();
*/
