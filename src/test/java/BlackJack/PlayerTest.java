package BlackJack;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerTest {

    private Player player;

    @BeforeEach
    public void setup() {
        player = new Player();
    }

    @Test
    public void testConstructor() {
        assertNotNull(player.getHand());
        assertEquals(0, player.getScore());
        assertTrue(player.getHand().isEmpty());
    }

    @Test
    public void testAddCardAndScore() {
        player.addCard(new Card('H', 10));
        assertEquals(10, player.getScore());

        player.addCard(new Card('S', 1)); 
        assertEquals(21, player.getScore());

        player.addCard(new Card('D', 2));
        assertEquals(13, player.getScore()); 
    }

    @Test
    public void testClearHand() {
        player.addCard(new Card('H', 5));
        player.clearHand();
        assertTrue(player.getHand().isEmpty());
    }

    @Test
    public void testBlackJack() {
        player.addCard(new Card('H', 10));
        player.addCard(new Card('S', 1));
        assertTrue(player.blackJack());

        player.addCard(new Card('D', 2));
        assertFalse(player.blackJack());
    }

    @Test
    public void testIsBusted() {
        player.addCard(new Card('H', 10));
        player.addCard(new Card('D', 10));
        player.addCard(new Card('S', 5));
        assertTrue(player.isBusted());

        player.clearHand();
        player.addCard(new Card('C', 9));
        player.addCard(new Card('H', 1));
        assertFalse(player.isBusted());
    }

    @Test
    public void testIsWinner() {
        Dealer dealer = new Dealer();
        dealer.addCard(new Card('H', 10));
        dealer.addCard(new Card('D', 5));

        player.addCard(new Card('S', 10));
        player.addCard(new Card('C', 6));
        assertTrue(player.isWinner(dealer));

        dealer.addCard(new Card('H', 10)); 
        assertTrue(player.isWinner(dealer));

        
    }

    @Test
    public void testAceHandling() {
        player.addCard(new Card('H', 1)); 
        player.addCard(new Card('D', 1)); 
        player.addCard(new Card('S', 9));
        assertEquals(21, player.getScore());

        player.addCard(new Card('C', 2));
        assertEquals(13, player.getScore()); 
    }
}
