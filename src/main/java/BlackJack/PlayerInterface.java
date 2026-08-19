package BlackJack;

import java.util.List;

public interface PlayerInterface {
    void addCard(Card card);
    void clearHand();
    int getScore();
    List<Card> getHand();
    boolean isBusted();
    void updateScore();
    boolean blackJack();
    boolean isWinner(Dealer dealer);
    
}
    

