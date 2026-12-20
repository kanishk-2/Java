/*
Question: Write a Java program to print all natural numbers from 1 to n. - using while loop
Output:
1 2 3 4 5 ... n

Logic:
1. Prompt the user for upper bound n.
2. Start at 1 and increment up to n inclusive.
3. Print each natural number separated by a space.
*/

import java.util.Scanner;

public class NaturalNumbers1ToN {
    public static void main(String[] args) {

        // using for loop (equivalent)
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        sc.close();
    }
}

/*
        // using while loop
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int i = 1;

        while (i <= n) {
            System.out.print(i + " ");
            i++;
        }
        sc.close();
*/
