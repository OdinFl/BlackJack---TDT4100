package BlackJack;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class CardDeckTest {
    @Test
    public void testConstructor() {
        assertDoesNotThrow(() -> new CardDeck(1));
        assertDoesNotThrow(() -> new CardDeck(4));
       
        assertThrows(IllegalArgumentException.class, () -> new CardDeck(0));

        CardDeck cardDeck = new CardDeck(1);
        assertEquals(52, cardDeck.getCardCount());
    }

    @Test
    public void testDeal() {
        CardDeck cardDeck = new CardDeck(1);
        
        assertThrows(IllegalArgumentException.class, () -> cardDeck.getCard(53));

        Card card = cardDeck.getCard(0);
        Card card2 = cardDeck.getCard(1);

        assertEquals(card, cardDeck.deal());
        assertEquals(card2, cardDeck.deal());

        assertEquals(50, cardDeck.getCardCount());
    }
}
