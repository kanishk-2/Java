/*
Question: Print an inverted centered alphabet pyramid of height N using Scanner
input with alternating uppercase and lowercase ASCII characters.

Expected Output (N = 5):
EdCbAbCdE
 EdCbCdE
  EdCdE
   EdE
    E
*/
import java.util.Scanner;

public class Example05 {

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

		/*
		Equivalent while-loop version:
		int i = 1;
		while (i <= N) {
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

			int k = i + 1;
			while (k <= N) {
				if (k % 2 == 1)
					System.out.print((char) (k + 64));
				else
					System.out.print((char) (k + 96));
				k++;
			}

			System.out.println();
			i++;
		}
		*/
		scanner.close();
	}

}