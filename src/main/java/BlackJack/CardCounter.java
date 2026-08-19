package BlackJack;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;  

public class CardCounter {
  private static final String FILE_NAME = "Black-Jack-Java-\\src\\main\\java\\BlackJack\\card_count.txt";

  public void updateCount(Card card){
    int face = card.getFace();
    int count = getRunningCount();

    if (face >= 2 && face <= 6){
      count += 1;
    }
    else if(face >= 10 || face == 1) {
      count -= 1;
    }

    writeToFile(count);
  }
  
  public int getRunningCount(){
    try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
      String line = reader.readLine();
      if (line != null) {
        return Integer.parseInt(line);
    } else {
        return 0;
    }
    } catch (IOException | NumberFormatException e) {
      return 0;
    }
  }

  public void resetCount(){
    writeToFile(0);
  }

  private void writeToFile(int n){
    try (FileWriter writer = (new FileWriter(FILE_NAME))) {
      writer.write(String.valueOf(n));
    } catch (IOException e) {
      System.err.println("Feil ved skriving til fil: " + e.getMessage());
    }
  }

  
}