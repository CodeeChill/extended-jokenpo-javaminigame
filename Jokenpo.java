import java.util.Random;
import java.util.Scanner;

public class Jokenpo {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] choices = {"Rock", "Paper", "Scissors", "Lizard", "Spock"};
        play(sc, choices);

        sc.close();
    }

    private static void play(Scanner sc, String[] choices) {
        var again = true;
        do {  
            Random random = new Random();

            System.out.println("=== Rock, Paper, Scissors, Lizard, Spock ===");
            System.out.println("Choose one: ");
            for (int i = 0; i < choices.length; i++) {
                System.out.println(i + " - " + choices[i]);
            }

            var playerChoice = makeChoice(sc, choices);

            int computerChoice = random.nextInt(choices.length);
            System.out.println("You chose: " + choices[playerChoice]);
            System.out.println("Computer chose: " + choices[computerChoice]);

            // Check winner
            if (playerChoice == computerChoice) {
                System.out.println("It's a tie!");
            } else if (isPlayerWinner(playerChoice, computerChoice)) {
                System.out.println("You win!");
            } else {
                System.out.println("Computer wins!");
            }

            sc.nextLine();
            System.out.println("Play again? (S/N)");
            var asw = sc.nextLine().toUpperCase();
            again = "S".equals(asw);
        } while (again);
    }

    private static int makeChoice(Scanner sc, String[] choices) {
        try {
            System.out.print("Your choice: ");
            int playerChoice = sc.nextInt();

            if (playerChoice < 0 || playerChoice >= choices.length) {
                System.out.println("Invalid choice! Try again.");
                return makeChoice(sc, choices);
            }
            return playerChoice;
        } catch (Exception e) {
            System.out.println("Invalid choice! Try again.");
            sc.nextLine();
            return makeChoice(sc, choices);
        }
    }

    private static boolean isPlayerWinner(int player, int computer) {
        return (player == 0 && (computer == 2 || computer == 3)) // Rock beats Scissors & Lizard
        || (player == 1 && (computer == 0 || computer == 4)) // Paper beats Rock & Spock
        || (player == 2 && (computer == 1 || computer == 3)) // Scissors beats Paper & Lizard
        || (player == 3 && (computer == 1 || computer == 4)) // Lizard beats Paper & Rock
        || (player == 4 && (computer == 0 || computer == 2)); // Spock beats Rock & Scissors
    }

}