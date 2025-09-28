import java.util.Random;

public class Deck {
    private Card[] cards;
    private int top = 0;

    public Deck() {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        cards = new Card[suits.length * ranks.length];
        int idx = 0;

        //adds all cards to deck and shuffles
        for (String s : suits) {
            for (String r : ranks) {
                cards[idx++] = new Card(r, s);
            }
        }
        shuffle();
    }

    public void shuffle() {
        Random rnd = new Random();
        for (int i = cards.length - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1);
            Card tmp = cards[i];
            cards[i] = cards[j];
            cards[j] = tmp;
        }
        top = 0;
    }

    public Card draw() {
        //checks to make sure that top is not out of bounds
        if (top >= cards.length) {
            shuffle();
        }
        return cards[top++];
    }
}
