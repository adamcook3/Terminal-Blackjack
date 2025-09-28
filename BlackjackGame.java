import java.util.Scanner;
import java.util.List;

public class BlackjackGame {
    private Player[] players;

    public BlackjackGame(Player[] players) {
        this.players = players;
    }

    //plays round, gets called again after player choice
    public void playRound(Scanner scanner) {
        Deck deck = new Deck();

        //reset players
        for (Player p : players) {
            p.reset();
        }

        // initial two card deal
        for (Player p : players) {
            p.addCard(deck.draw());
            p.addCard(deck.draw());
        }

        Player dealer = new Player("Dealer");
        dealer.addCard(deck.draw());
        dealer.addCard(deck.draw());

        //players' turns
        for (Player p : players) {
            while (!p.isBusted() && !p.stood) {
                System.out.println();
                System.out.println(p.name + "'s hand: " + handString(p.hand) + " (" + p.getValue() + ")");
                System.out.println("Dealer shows: " + dealer.hand.get(0).toString());
                System.out.print(p.name + ", hit or stand? (h/s): ");
                String ans = scanner.nextLine().trim().toLowerCase();
                if (ans.startsWith("h")) {
                    Card c = deck.draw();
                    System.out.println("You draw: " + c);
                    p.addCard(c);
                    if (p.isBusted()) System.out.println(p.name + " busted with " + p.getValue() + "!");
                } else {
                    p.stood = true;
                }
            }
        }

        //dealer's turn
        System.out.println();
        System.out.println("Dealer's hidden card: " + dealer.hand.get(1).toString());
        while (dealer.getValue() < 17) {
            Card c = deck.draw();
            System.out.println("Dealer draws: " + c);
            dealer.addCard(c);
        }
        System.out.println("Dealer's final hand: " + handString(dealer.hand) + " (" + dealer.getValue() + ")");
        if (dealer.getValue() > 21) System.out.println("Dealer busted!");

        //results
        System.out.println();
        for (Player p : players) {
            System.out.print(p.name + ": " + handString(p.hand) + " (" + p.getValue() + ") -> ");
            if (p.isBusted()) {
                System.out.println("Lose (busted)");
            } else if (dealer.getValue() > 21) {
                System.out.println("Win (dealer busted)");
            } else if (p.getValue() > dealer.getValue()) {
                System.out.println("Win");
            } else if (p.getValue() == dealer.getValue()) {
                System.out.println("Push (tie)");
            } else {
                System.out.println("Lose");
            }
        }

        System.out.println("\nRound complete.");
    }

    //helps print cards in hand
    private String handString(List<Card> hand) {
        if (hand == null || hand.isEmpty()) return "";
        String[] parts = new String[hand.size()];
        for (int i = 0; i < hand.size(); i++) {
            parts[i] = hand.get(i).toString();
        }
        return String.join(", ", parts);
    }
}
