/*
Question: Write a Java program to print all natural numbers in reverse (from n to 1). - using while loop
Output:
n n-1 ... 3 2 1

Logic:
1. Prompt the user for starting number n.
2. Count backward by 1 while i >= 1 so 1 is included.
3. Print each number separated by a space.
*/

import java.util.Scanner;

public class ReverseNaturalNumbers {
    public static void main(String[] args) {

        // using for loop (equivalent)
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {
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
        int i = n;

        while (i >= 1) {
            System.out.print(i + " ");
            i--;
        }
        sc.close();
*/
