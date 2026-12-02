/*
Q1. Bank Withdrawal
Problem Statement: You have ₹1000 in your bank account. 
A customer keeps withdrawing money where the 1st withdrawal is ₹100, 2nd is ₹150, 
3rd is ₹200, 4th is ₹250, and each subsequent withdrawal increases by ₹50. 
Stop when the customer does not have enough money for the next withdrawal.

Question: How many withdrawals were successful and how much money is remaining?
*/

public class Atm {
    public static void main(String[] args) {

        // using while loop
        double balance = 1000.0; // Initial bank balance
        int amt = 100;           // First withdrawal amount
        int noOfTransctn = 0;    // Counter for successful withdrawals

        // Keep withdrawing as long as balance is enough for amt
        while (balance >= amt) {
            balance = balance - amt; // Deduct withdrawal amount from balance
            amt = amt + 50;          // Increase next withdrawal amount by 50
            noOfTransctn++;          // Increment successful transaction count
        }

        System.out.println("Successful withdrawals: " + noOfTransctn);
        System.out.println("Remaining balance: " + balance);
    }
}

/*
        // using for loop
        double balance = 1000.0; // Initial bank balance
        int noOfTransctn = 0;    // Counter for successful withdrawals

        // Start amt at 100; run while balance >= amt; increase amt by 50 each step
        for (int amt = 100; balance >= amt; amt = amt + 50) {
            balance = balance - amt; // Deduct withdrawal amount
            noOfTransctn++;          // Increment transaction count
        }

        System.out.println("Successful withdrawals: " + noOfTransctn);
        System.out.println("Remaining balance: " + balance);
*/
