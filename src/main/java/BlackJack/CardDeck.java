package BlackJack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CardDeck {
    private List<Card> cardDeck = new ArrayList<>();;

    public CardDeck(int n) {
        if (n < 1){
            throw new IllegalArgumentException("Ikke lov med null eller negative tall");
        } 
        List<Character> suits = Arrays.asList('S', 'H', 'D', 'C');
        for (int k = 0; k < n; k++) {
            for (int j = 0; j < 4; j++) {
                for (int i = 1; i <= 13; i++) {
                    cardDeck.add(new Card(suits.get(j), i));
                }
            }
        }
        shuffleRandomly();
    }

    public int getCardCount() {
        return cardDeck.size();
    }

    public Card getCard(int n) {
        if (n > cardDeck.size()) {
            throw new IllegalArgumentException("Ikke så mange kort i stokken");
        }

        return cardDeck.get(n);
    }

    public void shuffleRandomly() {
        List<Card> shuffleDeck = new ArrayList<>();
        int length = cardDeck.size();

        for (int i = 0; i < length; i++) {
            int tall = (int)(Math.random() * cardDeck.size());
            shuffleDeck.add(cardDeck.get(tall));
            cardDeck.remove(tall);
        }

        cardDeck = shuffleDeck;
    }

    public Card deal() {
        return cardDeck.remove(0);   
    }
}
