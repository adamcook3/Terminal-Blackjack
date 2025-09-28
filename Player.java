import java.util.List;
import java.util.ArrayList;

public class Player {
    public final String name;
    public final List<Card> hand = new ArrayList<Card>();
    public boolean stood = false;

    public Player(String name) {
        this.name = name;
    }

    public void addCard(Card c) {
        hand.add(c);
    }
    //returns hand value
    public int getValue() {
        int total = 0;
        int aces = 0;
        for (Card c : hand) {
            int v = c.getBaseValue();
            if (v == 1) {
                aces++;
            }
            total += v;
        }
        //try to upgrade aces to 11
        for (int i = 0; i < aces; i++) {
            if (total + 10 <= 21) total += 10;
        }
        return total;
    }

    public boolean isBusted() {
        return getValue() > 21;
    }

    //reset player hand for a new round
    public void reset() {
        hand.clear();
        stood = false;
    }
}
