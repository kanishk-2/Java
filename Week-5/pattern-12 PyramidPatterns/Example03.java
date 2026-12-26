/*
Question: Print an inverted centered pyramid of height N where even positions
inside each row are spaces and odd positions are stars.

Expected Output (N = 5):
* * * * *
 * * * *
  * * *
   * *
    *

*/
import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		int N;
		System.out.println("Enter N Value");
		Scanner scanner = new Scanner(System.in);
		N = scanner.nextInt();

		// Approach A : Single (2 * i - 1) loop with parity filter
		for (int i = N; i >= 1; i--) {
			for (int sp = i; sp < N; sp++)
				System.out.print(" ");
			for (int j = 1; j <= (2 * i - 1); j++) {
				if (j % 2 == 0)
					System.out.print(" ");
				else
					System.out.print("*");
			}
			System.out.println();
		}

		/*
		Alternative Logic : Forward j (1..i) + reverse k (i-1..1) with parity check
		for (int i = N; i >= 1; i--) {
			for (int sp = i; sp < N; sp++)
				System.out.print(" ");
			for (int j = 1; j <= i; j++) {
				if (j % 2 == 0)
					System.out.print(" ");
				else
					System.out.print("*");
			}
			for (int k = i - 1; k >= 1; k--) {
				if (k % 2 == 0)
					System.out.print(" ");
				else
					System.out.print("*");
			}
			System.out.println();
		}
		*/

		scanner.close();
	}

}