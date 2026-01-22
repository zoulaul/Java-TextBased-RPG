import java.util.Scanner;
import java.util.Random; // IMPORT THE DICE TOOL


public class Arena {
    //this to bring the parent from main file
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        Random dice = new Random();// 2. creating the Dice Object

        GameCharacter player1 = new Warrior("Naif");
        GameCharacter player2 = new Mage("Merlin");

        System.out.println("--- Battle start ---");

        while (player1.getHealth() > 0 && player2.getHealth() > 0) {
            System.out.println("Naif HP:" + player1.getHealth());
            System.out.println("Merlin HP:" + player2.getHealth());
            System.out.println("Type 1 to Attack, 2 to Heal");

            // Fix 2: Empty brackets for nextInt()
            int E = keyboard.nextInt();

            if (E == 1) {
                // 3.YOUR TURN
                // We Want damage between 10 and 50
                // dice.nextInt(41) gives 0-40. plus 10 makes it 10-50.
                int playerDamage = dice.nextInt(41) + 10;

                System.out.println("You attack!");
                player1.attack();
                player2.takeDamage(playerDamage);//Use the random number
            }
            // OPTION 2: HEAL (New!)
            else if (E == 2) {
                int healAmount = dice.nextInt(21) + 10; // Heals 10-30 HP
                System.out.println("You chose to drink a potion!");
                player1.heal(healAmount);
            }
                // AUTOMATIC ENEMY TURN
                // Check if Merlin survived your hit first!
                if (player2.getHealth() > 0) {
                    // Merlin is unstable! he hits between 5 and 60
                    int enemyDamage = dice.nextInt(51)+10;


                    System.out.println("\nMerlin fights back!");
                    player2.attack();
                    //use random numbers1
                    player1.takeDamage(enemyDamage); // He hits harder!

                }

        }
        System.out.println("--- Game Over ----");

        // Bonus: Tell us who won
        if (player1.getHealth() > 0) {
            System.out.println("You Won!");
        } else {
            System.out.println("You Died...");
        }
    }
}