/*
Question: Combine the inverted and upright alternating-case letter pyramids
into a single hourglass pattern of height N without repeating the middle row.

Expected Output (N = 5):
EdCbAbCdE
 EdCbCdE
  EdCdE
   EdE
    E
   EdE
  EdCdE
 EdCbCdE
EdCbAbCdE
*/
import java.util.Scanner;

public class Example06 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int N;
		System.out.println("Enter N");
		N = scanner.nextInt();

		for (int i = 1; i <= N; i++) {
			for (int sp = 1; sp < i; sp++)
				System.out.print(" ");

			for (int j = N; j >= i; j--) {
				if (j % 2 == 1)
					System.out.print((char) (j + 64));
				else
					System.out.print((char) (j + 96));
			}

			for (int k = i + 1; k <= N; k++) {
				if ((k) % 2 == 1)
					System.out.print((char) (k + 64));
				else
					System.out.print((char) (k + 96));
			}

			System.out.println();
		}

		for (int i = N - 1; i >= 1; i--) {
			for (int sp = 1; sp < i; sp++)
				System.out.print(" ");

			for (int j = N; j >= i; j--) {
				if (j % 2 == 1)
					System.out.print((char) (j + 64));
				else
					System.out.print((char) (j + 96));
			}

			for (int k = i; k < N; k++) {
				if ((k + 1) % 2 == 1)
					System.out.print((char) (k + 1 + 64));
				else
					System.out.print((char) (k + 1 + 96));
			}

			System.out.println();
		}

		scanner.close();
	}

}