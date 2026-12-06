/*
Example07. Multiplication Table of 10 with Alignment Formatting
Question: How do you print the multiplication table of 10 (10 to 100) using standard println, 
right-aligned printf (%4d), and left-aligned printf (%-4d) separated by dashes?
Output:
10
20
30
40
50
60
70
80
90
100
------------------
  10
  20
  30
  40
  50
  60
  70
  80
  90
 100
------------------
10  
20  
30  
40  
50  
60  
70  
80  
90  
100 
Logic: Keep num = 10 and run three separate loops with i from 1 to 10 printing num * i using println, 
right-aligned "%4d\n", and left-aligned "%-4d\n", with dashed dividers in between.
*/

public class Example07 {
    public static void main(String[] args) {

        // using for loop
        int num = 10;

        for (int i = 1; i <= 10; i++) {
            System.out.println(num * i);
        }

        System.out.println("------------------");

        for (int i = 1; i <= 10; i++) {
            System.out.printf("%4d\n", num * i);
        }

        System.out.println("------------------");

        for (int i = 1; i <= 10; i++) {
            System.out.printf("%-4d\n", num * i);
        }
    }
}

/*
        // using while loop
        int num = 10;
        int i = 1;

        while (i <= 10) {
            System.out.println(num * i);
            i++;
        }

        System.out.println("------------------");

        i = 1;
        while (i <= 10) {
            System.out.printf("%4d\n", num * i);
            i++;
        }

        System.out.println("------------------");

        i = 1;
        while (i <= 10) {
            System.out.printf("%-4d\n", num * i);
            i++;
        }
*/
