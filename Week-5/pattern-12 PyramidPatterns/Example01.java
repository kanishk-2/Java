/*
Question: Print an upright centered star pyramid of height N using Scanner input.

Expected Output (N = 5):
    *
   ***
  *****
 *******
*********
*/

import java.util.Scanner;

public class Example01 {

	public static void main(String[] args) {
		int N;
		System.out.println("Enter N Value");
		Scanner scanner = new Scanner(System.in);
		N = scanner.nextInt();

		// Approach A : Split stars into left half (1..i) and right half (1..<i)
		for (int i = 1; i <= N; i++) {
			for (int sp = i; sp < N; sp++)
				System.out.print(" ");
			for (int j = 1; j <= i; j++)
				System.out.print("*");
			for (int k = 1; k < i; k++)
				System.out.print("*");
			System.out.println();
		}

		/*
		Alternative Logic: Single odd-count formula (2 * i - 1)
		for (int i = 1; i <= N; i++) {
			for (int sp = i; sp < N; sp++)
				System.out.print(" ");
			for (int j = 1; j <= (2 * i - 1); j++)
				System.out.print("*");
			System.out.println();
		}
		*/

		scanner.close();
	}

}