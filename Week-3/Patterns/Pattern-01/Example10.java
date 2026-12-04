/*
Example10. Sequential Alphabet Grid Using ASCII (64 + cnt)
Question: How do you print consecutive characters starting from 'A' in a left-aligned 5x5 grid using cnt?

Output:
A   B   C   D   E   
F   G   H   I   J   
K   L   M   N   O   
P   Q   R   S   T   
U   V   W   X   Y 
  
Logic: Start cnt at 1 and run nested loops i (1 to 5) and j (1 to 5), printing (char)(64 + cnt) with printf("%-4c", (64 + cnt)) and incrementing cnt after each step.
*/

public class Example10 {
    public static void main(String[] args) {

        // using for loop
        int cnt = 1;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%-4c", (64 + cnt));
                cnt++;
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int cnt = 1;
        int i = 1;

        while (i <= 5) {
            int j = 1;
            while (j <= 5) {
                System.out.printf("%-4c", (64 + cnt));
                cnt++;
                j++;
            }
            System.out.println();
            i++;
        }
*/
