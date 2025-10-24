import java.util.Random;
import java.util.Scanner;

public class craps {
    public static void main(String[] args) {

        Scanner inputScanner = new Scanner(System.in);
        Random diceRoller = new Random();
        boolean playAgain = true;
        System.out.println("Welcome to the Craps Game!");

        while (playAgain) {

            System.out.println("\nPress Enter to roll your dice");
            inputScanner.nextLine();

            int die1 = diceRoller.nextInt(6) + 1;
            int die2 = diceRoller.nextInt(6) + 1;
            int diceSum = die1 + die2;
            System.out.println("You rolled: " + die1 + " + " + die2 + " = " + diceSum);

            if (diceSum == 2 || diceSum == 3 || diceSum == 12) {
                System.out.println("Oh no, that's Craps! You lose.");

            } else if (diceSum == 7 || diceSum == 11) {
                System.out.println("That's a Natural, you win!");

            } else {
                int point = diceSum;
                System.out.println(point + " is now the point. Time to roll again");

                boolean keepRolling = true;
                while (keepRolling) {
                    System.out.println("\nTrying for point " + point + ". Press Enter to roll again");
                    inputScanner.nextLine();

                    die1 = diceRoller.nextInt(6) + 1;

                    die2 = diceRoller.nextInt(6) + 1;

                    diceSum = die1 + die2;

                    System.out.println("You rolled: " + die1 + " + " + die2 + " = " + diceSum);

                    if (diceSum == point) {
                        System.out.println("You made the point, you win!");
                        keepRolling = false;
                    } else if (diceSum == 7) {
                        System.out.println("You rolled a 7, you lose.");
                        keepRolling = false;
                    }
                }
            }

            System.out.println("\nDo you want to play again? (Y/N)");
            String userResponse = inputScanner.next();
            inputScanner.nextLine();
            if (!userResponse.equalsIgnoreCase("y")) {
                playAgain = false;
            }
        }
        System.out.println("\nThank you for playing");
        inputScanner.close();


    }
}

