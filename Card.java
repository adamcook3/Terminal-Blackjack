public class Card {
    public final String rank;
    public final String suit;

    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public int getBaseValue() {
        if (rank.equals("A")) {
            return 1; //may be changed to 11 later
        } 
        else if (rank.equals("J") || rank.equals("Q") || rank.equals("K")) {
            return 10;
        }
        else {
            return Integer.parseInt(rank);
        }
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
