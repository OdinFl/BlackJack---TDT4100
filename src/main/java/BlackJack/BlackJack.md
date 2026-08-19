``` mermaid
classDiagram
    class Card{
        -char suit
        -int face
        +char getSuit()
        +int getFace()    
    }

    class CardDeck{
        -List cardDeck
        +int getCardCount()
        +Card getCard(int n)
        +void shuffleRandomly()
        +Card deal()
    }


    class PlayerInterface{
        <<interface>>
        void addCard(Card card)
        void clearHand()
        int getScore()
        List<Card> getHand()
        boolean isBusted()
        void updateScore()
        boolean blackJack()
        boolean isWinner(Dealer dealer)
    }

    class Player{
        #List<Card> hand
        #int score
        #int aceCount
        +void addCard(Card card)
        +void clearHand()
        +int getScore()
        +List<Card> getHand()
        +boolean isBusted()
        +void updateScore()
        +boolean blackJack()
        +boolean isWinner(Dealer dealer)
    }

    class Dealer{
        +boolean needToHit()
        +int valueFirstCard()
    }

    class CardCounter{
        -String FILE_NAME
        +void updateCount(Card card)
        +int getRunningCount()
        +void resetCount()
        +void writeToFile(int n)
    }

    CardDeck "1" --|> "0..*" Card
    Player "1" --|> "0..*" Card
    Dealer "1" --|> "0..*" Card
    Player <|.. PlayerInterface : Implements
    Dealer --|> Player : Extends
```