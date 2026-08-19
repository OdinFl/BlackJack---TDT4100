package BlackJack;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.FileWriter;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CardCountTest {
    private CardCounter counter;
    private static final String FILE_NAME = "src\\main\\java\\BlackJack\\card_count.txt";

    @BeforeEach
    void setUp() throws IOException {
        counter = new CardCounter();
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            writer.write("0");
        }
    }

     @Test
    void testInitial() {
        assertEquals(0, counter.getRunningCount());
    }

    @Test
    void testUpdateCount() {
        Card card = new Card('H', 2);
        counter.updateCount(card);
        assertEquals(1, counter.getRunningCount());
        Card card1 = new Card('D', 10);
        counter.updateCount(card1);
        assertEquals(0, counter.getRunningCount());
        Card card2 = new Card('C', 7); 
        counter.updateCount(card2);
        assertEquals(0, counter.getRunningCount());
    }
    
    @Test
    void testResetCount() {
        counter.updateCount(new Card('S', 3)); 
        counter.resetCount();
        assertEquals(0, counter.getRunningCount());
    }
}
