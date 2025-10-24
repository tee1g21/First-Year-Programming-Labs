package lab9part2;
import com.sun.source.tree.WhileLoopTree;

import java.util.ArrayList;

public class Quiz {

    protected FlashCardReader fcr;
    protected ArrayList<FlashCard> flashcards;

    public Quiz(String filename){
        fcr = new FlashCardReader(filename);
        flashcards = fcr.getFlashCards();
        play();
    }

  public static void main(String[] args) {
    Quiz quiz = new Quiz("Questions.txt");
  }

    public void play(){
        Toolbox toolbox = new Toolbox();

        for (int i = 0; i < flashcards.size(); i++) {
            System.out.println(flashcards.get(i).getQuestion());
            String input = toolbox.readStringFromCmd();
            if (input.equals(flashcards.get(i).getAnswer())){
                System.out.println("right");
            }else{
                System.out.println("wrong");
                System.out.println("Correct Answer: " + flashcards.get(i).answer);
            }

        }
    }

}
