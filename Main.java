import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Blackjack!\n");
        System.out.print("How many players (1-5)? ");
        int numPlayers = readIntInRange(scanner, 1, 5);
        
        //sets up players
        Player[] players = new Player[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter name for player " + (i + 1) + ": ");
            String name = scanner.nextLine().trim();
            if (name.length() == 0) name = "Player" + (i + 1);
            players[i] = new Player(name);
        }

        //starts game
        BlackjackGame game = new BlackjackGame(players);

        //game loops until player quits
        while (true) {
            game.playRound(scanner);
            System.out.print("Play another round? (y/n): ");
            String ans = scanner.nextLine().trim().toLowerCase();
            if (!ans.startsWith("y")) {
                break;
            }
        }

        System.out.println("Thanks for playing, goodbye!");
        scanner.close();
    }

    private static int readIntInRange(Scanner scanner, int min, int max) {
        while (true) {
            String line = scanner.nextLine().trim();
            //checks if input is a digit within range
            if (line.matches("\\d+")) {
                int v = Integer.parseInt(line);
                if (v >= min && v <= max) {
                    return v;
                }
            }
            System.out.print("Please enter a number between " + min + " and " + max + ": ");
        }
    }
}
