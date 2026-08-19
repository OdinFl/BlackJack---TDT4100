package BlackJack;

public class Card {
    private char suit;
    private int face;

    public Card(char suit, int face) {
        if (face < 1 || face > 13) {
            throw new IllegalArgumentException("Ugyldig tall");
        }
        else if (suit != 'S' && suit != 'D' && suit != 'H' && suit != 'C') {
            throw new IllegalArgumentException("Ugyldig sort");
        }

        this.face = face;
        this.suit = suit;
    }

    public char getSuit() {
        return this.suit;
    }

    public int getFace() {
        return this.face;
    }

    @Override
    public String toString() {
        String tekst = "";
        tekst += this.suit;
        tekst += this.face;
        return tekst;
    }
}
