package BlackJack;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class BlackJackController {
    private CardDeck cardDeck;
    private final Player player;        
    private final Dealer dealer;
    private CardCounter cardCounter = new CardCounter();
        
    @FXML private Label playerHandLabel, dealerHandLabel, playerScore, dealerScore, statusLabel, cardCount;
    @FXML private Button hitButton, standButton, resetButton;
    
    public BlackJackController() {
        this.cardDeck = new CardDeck(8);
        this.player = new Player();
        this.dealer = new Dealer();
    }
    
    @FXML
    public void initialize() {
        activateButtons();
        cardCounter.resetCount();
        giveCards();
    }
    
    public void giveCards(){
        Card p1 = cardDeck.deal();
        Card d1 = cardDeck.deal();
        Card p2 = cardDeck.deal();
        Card d2 = cardDeck.deal();

        this.player.addCard(p1);
        this.dealer.addCard(d1);
        this.player.addCard(p2);
        this.dealer.addCard(d2);

        cardCounter.updateCount(p1);
        cardCounter.updateCount(p2);
        cardCounter.updateCount(d1);
        cardCounter.updateCount(d2);

        // Sjekker om spiller har blackjack siden da skal ikke dealer trekke flere kort
        if (player.blackJack()){
            checkWinner();
            updateViewEnd();
        } else{
            updateViewPlaying();
        }
    }
    
    @FXML
    public void playerHits(){
        Card card = cardDeck.deal();
        this.player.addCard(card);
        this.cardCounter.updateCount(card);
        updateViewPlaying();
    
        if(player.blackJack()){
            while (dealer.needToHit()) {
                dealer.addCard(cardDeck.deal());
            }
            checkWinner();
            updateViewEnd();
            disableButtons();
        }
    
        if (player.isBusted()){
            updateViewEnd();
            statusLabel.setText("You busted!");
            disableButtons();
        }
    }
    
    @FXML
    public void playerStands() {
        while (dealer.needToHit()) {
            Card card = cardDeck.deal();
            this.cardCounter.updateCount(card);
            dealer.addCard(card);
        }
        updateViewEnd();
        checkWinner();
    }
    
    @FXML
    public void reset(){
        if (cardDeck.getCardCount() < 20){
            this.cardCounter.resetCount();
            this.cardDeck = new CardDeck(8);
        }

        player.clearHand();
        dealer.clearHand();

        dealerHandLabel.setText("Dealer's Hand: ");
        playerHandLabel.setText("Player's Hand: ");
        playerScore.setText("Player's Score: 0");
        dealerScore.setText("Dealer's Score: 0");
        statusLabel.setText("");

        activateButtons();
        giveCards();
    }

    private void updateViewPlaying() {
        playerHandLabel.setText("Players hand: " + player.getHand().toString());
        dealerHandLabel.setText("Dealers hand " + dealer.getHand().get(0).toString());
        if(player.aceCount > 0){
            playerScore.setText("Players Score: " + (player.getScore() - 10) + "/" + player.getScore());
        } else{
            playerScore.setText("Players Score: " + player.getScore());
        }
        dealerScore.setText("Dealers Score:" + dealer.valueFirstCard());
        cardCount.setText("Count: " + cardCounter.getRunningCount());
    }   

    private void updateViewEnd(){
        playerHandLabel.setText("Players hand: " + player.getHand().toString());
        dealerHandLabel.setText("Dealers hand: " + dealer.getHand().toString());
        playerScore.setText("Players Score: " + player.getScore());
        dealerScore.setText("Dealers Score:" + dealer.getScore());
        cardCount.setText("Count: " + cardCounter.getRunningCount());
    }

    private void checkWinner() {
        if (player.getScore() == dealer.getScore()) {
            statusLabel.setText("It's a draw!");
        } else if (player.isWinner(dealer)) {
            if (player.blackJack()){
                statusLabel.setText("You got blackjack!");
            } else{
                statusLabel.setText("You win!");
            } 
        } else {
            statusLabel.setText("Dealer wins!");
        }

        disableButtons();
    }

    private void activateButtons(){
        resetButton.setDisable(true);
        hitButton.setDisable(false);
        standButton.setDisable(false);
    }

    private void disableButtons() {
        resetButton.setDisable(false);
        hitButton.setDisable(true);
        standButton.setDisable(true);
    }
}