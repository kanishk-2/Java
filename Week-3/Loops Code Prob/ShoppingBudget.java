/*
Q2. Shopping Within Budget
Problem Statement: You have ₹2000. 
You keep buying products where the price of the 1st product is ₹200, 2nd is ₹300, 
3rd is ₹400, and the price of every next product increases by ₹100. 
Stop when you don't have enough money to buy the next product.

Question: How many products did you buy?
*/

public class ShoppingBudget {
    public static void main(String[] args) {

        // using while loop
        double money = 2000.0; // Initial budget
        int price = 200;       // Price of the 1st product
        int noOfItems = 0;     // Counter for products bought

        // Buy next product only if remaining money covers its price
        while (money >= price) {
            money = money - price; // Deduct product price from money
            price = price + 100;   // Increase next product price by 100
            noOfItems++;           // Increment purchased item count
        }

        System.out.println("Total products bought: " + noOfItems);
    }
}

/*
        // using for loop
        double money = 2000.0; // Initial budget
        int noOfItems = 0;     // Counter for products bought

        // Start price at 200; run while money >= price; increase price by 100 each step
        for (int price = 200; money >= price; price = price + 100) {
            money = money - price; // Deduct product price from money
            noOfItems++;           // Increment purchased item count
        }

        System.out.println("Total products bought: " + noOfItems);
*/
