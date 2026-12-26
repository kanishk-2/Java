/*
Question: Print an upright centered alphabet pyramid of height N using Scanner
input, alternating uppercase (odd index + 64) and lowercase (even index + 96).

Expected Output (N = 5):
    E
   EdE
  EdCdE
 EdCbCdE
EdCbAbCdE
*/
import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int N;
		System.out.println("Enter N");
		N = scanner.nextInt();

		for (int i = N; i >= 1; i--) {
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

		/*
		Equivalent while-loop version:
		int i = N;
		while (i >= 1) {
			int sp = 1;
			while (sp < i) {
				System.out.print(" ");
				sp++;
			}

			int j = N;
			while (j >= i) {
				if (j % 2 == 1)
					System.out.print((char) (j + 64));
				else
					System.out.print((char) (j + 96));
				j--;
			}

			int k = i;
			while (k < N) {
				if ((k + 1) % 2 == 1)
					System.out.print((char) (k + 1 + 64));
				else
					System.out.print((char) (k + 1 + 96));
				k++;
			}

			System.out.println();
			i--;
		}
		*/
		scanner.close();
	}

}