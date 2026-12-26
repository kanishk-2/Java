/*
Question: Print a hollow star pyramid of height N where row 1 is solid and
rows 2..N have left/right star wings separated by a growing center space gap.

Expected Output (N = 5):
*********
**** ****
***   ***
**     **
*       *
*/
import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int N;
		System.out.println("Enter N");
		N = scanner.nextInt();

		for (int i = 1; i <= N; i++) {
			if (i == 1) {
				for (int j = 1; j < 2 * N; j++)
					System.out.print("*");
			} else {
				for (int j = i; j <= N; j++) {
					System.out.print("*");
				}

				// pyramid of spaces
				for (int sp = 1; sp <= (2 * i - 3); sp++)
					System.out.print(" ");

				for (int j = i; j <= N; j++) {
					System.out.print("*");
				}
			}
			System.out.println();
		}

		scanner.close();
	}

}