package BlackJack;

import java.util.ArrayList;
import java.util.List;

public class Player implements PlayerInterface{
    protected List<Card> hand;
    protected int score;
    protected int aceCount;


    public Player() {
        this.hand = new ArrayList<>();
        this.score = 0;
        aceCount = 0;
    }

    @Override
    public void addCard(Card card) {
        hand.add(card);
        updateScore();
    }

    @Override
    public void clearHand(){
        this.hand.clear();
    }

    @Override
    public boolean blackJack(){
        return this.score == 21;
    }

    @Override
    public int getScore() {
        return this.score;
    }

    @Override
    public List<Card> getHand() {
        return this.hand;
    }

    @Override
    public boolean isBusted() {
        return this.score > 21;
    }

    @Override
    public boolean isWinner(Dealer dealer){
        if (dealer.isBusted() || this.getScore() > dealer.getScore()){
            return true;
        }
        return false;
        
    }

    @Override
    public void updateScore() {
        this.score = 0;
        int aceChecker = 0;
        for (Card card : hand) {
            if (card.getFace() == 1){
                this.score += 11;
                aceChecker += 1;
            }

            else if (card.getFace() > 10){
                this.score += 10;
            }

            else{
                this.score += card.getFace();
            }
        }

        while (score > 21 && aceChecker > 0){
            this.score -= 10;
            aceChecker -= 1;
        }
        this.aceCount = aceChecker;
    }  
    
}
