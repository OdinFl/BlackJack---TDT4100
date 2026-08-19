package BlackJack;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CardTest {

    @Test
    public void testConstructor() {
        assertDoesNotThrow(() -> new Card('S', 1));
        assertDoesNotThrow(() -> new Card('D', 13));
        assertDoesNotThrow(() -> new Card('H', 7));
        assertDoesNotThrow(() -> new Card('C', 10));
        
        assertThrows(IllegalArgumentException.class, () -> new Card('X', 5));
        assertThrows(IllegalArgumentException.class, () -> new Card('C', 14));
    }

    @Test
    public void testGetters() {
        Card card = new Card('C', 12);
        assertEquals('C', card.getSuit());
        assertEquals(12, card.getFace());


        card = new Card('S',  2);
        assertEquals('S', card.getSuit());
        assertEquals(2, card.getFace());
    }



}
