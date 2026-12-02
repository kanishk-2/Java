/*
Q5. Game Points Progression
Problem Statement: You start a game with 0 points, 
and each level gives points based on the level number (Level 1 gives 10 points).

Question: How many total points do you earn after completing 5 levels?
*/

public class GamePoints {
    public static void main(String[] args) {

        // using while loop
        int points = 0; // Starting points
        int level = 1;  // Starting level

        // Loop through levels 1 to 5 and add 10 * level points
        while (level <= 5) {
            points = points + (level * 10); // Add points earned at current level
            level++;                        // Move to the next level
        }

        System.out.println("Total points after level " + (level - 1) + ": " + points);
    }
}

/*
        // using for loop
        int points = 0; // Starting points
        int level = 1;  // Level tracker

        // Loop from level 1 to 5 and accumulate points
        for (; level <= 5; level++) {
            points = points + (level * 10); // Add points for the current level
        }

        System.out.println("Total points after level " + (level - 1) + ": " + points);
*/
