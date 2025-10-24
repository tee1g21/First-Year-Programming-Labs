package lab9part1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FlashCardReader {

  protected BufferedReader reader;

  public FlashCardReader(String filename) {
    try {
      this.reader = new BufferedReader(new FileReader(filename));
    } catch (FileNotFoundException e) {
      System.out.println("Error getting file:");
      e.printStackTrace();
    }
  }

  public String getLine() {
    String currentLine = "";
    try{
      currentLine = reader.readLine();
    } catch (IOException e){
      System.out.println("Error reading line:");
      e.printStackTrace();
    }
    return currentLine;

  }

  public boolean fileIsReady(){
    boolean ready = false;
    try{
      ready = reader.ready();
    } catch (NullPointerException | IOException e){
      System.out.println("Error accessing file:");
      e.printStackTrace();
    }
    return ready;
  }

}
