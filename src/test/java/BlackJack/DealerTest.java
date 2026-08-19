package BlackJack;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DealerTest {

    private Dealer dealer;

    @BeforeEach
    public void setup() {
        dealer = new Dealer();
    }

    @Test
    public void testNeedToHit() {
        dealer.addCard(new Card('H', 5));
        dealer.addCard(new Card('D', 6)); 
        assertTrue(dealer.needToHit());

        dealer.clearHand();
        dealer.addCard(new Card('S', 10));
        dealer.addCard(new Card('C', 6));
        assertTrue(dealer.needToHit());

        dealer.clearHand();
        dealer.addCard(new Card('H', 10));
        dealer.addCard(new Card('D', 7));
        assertFalse(dealer.needToHit());

        dealer.clearHand();
        dealer.addCard(new Card('H', 10));
        dealer.addCard(new Card('D', 9));
        assertFalse(dealer.needToHit());
    }

    @Test
    public void testValueFirstCard() {
        dealer.addCard(new Card('H', 7));
        assertEquals(7, dealer.valueFirstCard());

        dealer.clearHand();
        dealer.addCard(new Card('S', 1));
        assertEquals(11, dealer.valueFirstCard());

        dealer.clearHand();
        dealer.addCard(new Card('D', 13)); // Konge
        assertEquals(10, dealer.valueFirstCard());
    }
}
