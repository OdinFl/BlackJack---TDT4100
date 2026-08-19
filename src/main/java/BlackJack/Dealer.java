package BlackJack;

public class Dealer extends Player {

    public Dealer() {
        super();
    }

    public boolean needToHit(){
        return this.getScore() < 17;
    }

    public int valueFirstCard(){
        int face = hand.get(0).getFace();
        if (face == 1){
            face = 11;
        }

        else if (face > 10){
            face = 10;
        }
        
        return face;
    }
         
    
}
