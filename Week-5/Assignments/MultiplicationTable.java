/*
Question: Write a Java program to print a multiplication table of any number.
Output:
num * 1 = num
num * 2 = 2*num
...
num * 10 = 10*num

Logic:
1. Prompt the user for a target integer num and a table range limit (defaulting to 10 if needed).
2. Multiply num by each step i from 1 to limit.
3. Print each equation cleanly so operands and products stay aligned.
*/

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {

        // using for loop
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number for multiplication table: ");
        int num = sc.nextInt();
        System.out.print("Enter how far to multiply (e.g., 10): ");
        int limit = sc.nextInt();

        for (int i = 1; i <= limit; i++) {
            System.out.println(num + " * " + i + " = " + (num * i));
        }
        sc.close();
    }
}

/*
        // using while loop
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number for multiplication table: ");
        int num = sc.nextInt();
        System.out.print("Enter how far to multiply (e.g., 10): ");
        int limit = sc.nextInt();
        int i = 1;

        while (i <= limit) {
            System.out.println(num + " * " + i + " = " + (num * i));
            i++;
        }
        sc.close();
*/
