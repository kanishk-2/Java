/*
Question: Write a Java program to print all alphabets from a to z. - using while loop
Output:
a b c d ... z

Logic:
1. Fixed character range ('a' to 'z') requires no user input.
2. Step ch one character at a time from 'a' through 'z'.
3. Print each letter with a trailing space.
*/

public class AlphabetsAToZ {
    public static void main(String[] args) {

        // using for loop (equivalent)
        for (char ch = 'a'; ch <= 'z'; ch++) {
            System.out.print(ch + " ");
        }
    }
}

/*
        // using while loop
        char ch = 'a';

        while (ch <= 'z') {
            System.out.print(ch + " ");
            ch++;
        }
*/
