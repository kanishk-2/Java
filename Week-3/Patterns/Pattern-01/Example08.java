/*
Example08. ASCII Character Grid (ABCDE)
Question: How do you display num (65) and its char value, 
and print 5 rows of "ABCDE" using ASCII values?

Output:
65
A
ABCDE
ABCDE
ABCDE
ABCDE
ABCDE
Logic: Store 65 in num, cast (char) num to get 'A', 
and run nested loops i (1 to 5) and j (1 to 5) casting 
(char)(64 + j) to print 'A' through 'E' in each row.
*/

public class Example08 {
    public static void main(String[] args) {

        // using for loop
        int num = 65;
        System.out.println(num);
        System.out.println((char) (num));

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print((char) (64 + j));
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int num = 65;
        System.out.println(num);
        System.out.println((char) (num));

        int i = 1;
        while (i <= 5) {
            int j = 1;
            while (j <= 5) {
                System.out.print((char) (64 + j));
                j++;
            }
            System.out.println();
            i++;
        }
*/
