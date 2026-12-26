/*
Question: Print an inverted centered star pyramid of height N using Scanner input.

Expected Output (N = 5):
*********
 *******
  *****
   ***
    *
*/
import java.util.Scanner;

public class Example02 {

	public static void main(String[] args) {
		int N;
		System.out.println("Enter N Value");
		Scanner scanner = new Scanner(System.in);
		N = scanner.nextInt();

		// Approach A: Reverse outer loop (N down to 1) + (2 * i - 1) formula
		for (int i = N; i >= 1; i--) {
			for (int sp = i; sp < N; sp++)
				System.out.print(" ");
			for (int j = 1; j <= (2 * i - 1); j++)
				System.out.print("*");
			System.out.println();
		}

		/*
		Alternative Logic 1 : Forward outer loop (1..N) with shrinking bound
		for (int i = 1; i <= N; i++) {
			for (int sp = 1; sp < i; sp++)
				System.out.print(" ");
			for (int j = 1; j < (2 * (N - i + 1)); j++)
				System.out.print("*");
			System.out.println();
		}

		Alternative Logic 2 : Reverse outer loop + two star loops (i and i - 1)
		for (int i = N; i >= 1; i--) {
			for (int sp = i; sp < N; sp++)
				System.out.print(" ");
			for (int j = 1; j <= i; j++)
				System.out.print("*");
			for (int k = 1; k < i; k++)
				System.out.print("*");
			System.out.println();
		}
		*/

		scanner.close();
	}

}