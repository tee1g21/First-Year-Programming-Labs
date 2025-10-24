package lab9part3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.ArrayList;

public class Quiz {

  protected FlashCardReader fcr;
  protected ArrayList<FlashCard> flashcards;
  protected ArrayList<String> userAnswers;
  protected Integer score;
  protected Integer questionsCount;

  public static void main(String[] args) {
    Quiz quiz = new Quiz("Questions.txt");
  }

  public Quiz(String filename) {
    fcr = new FlashCardReader(filename);
    flashcards = fcr.getFlashCards();
    questionsCount = 0;
    score = 0;
    play(determineSave());
  }

  public void play(Boolean save) {
    Toolbox toolbox = new Toolbox();
    userAnswers = new ArrayList<String>();

    for (int i = 0; i < flashcards.size(); i++) {

      System.out.println(flashcards.get(i).getQuestion());
      questionsCount += 1;
      String input = toolbox.readStringFromCmd();

      if (input.equals(flashcards.get(i).getAnswer())) {

        System.out.println("right");
        score += 1;
        userAnswers.add(flashcards.get(i).getQuestion() + "," + input + ",right");

      } else {

        System.out.println("wrong");
        System.out.println("Correct Answer: " + flashcards.get(i).answer);
        userAnswers.add(flashcards.get(i).getQuestion() + "," + input + ",wrong");

      }
    }

    if (save) {
      save();
    }
  }

  public void save() {
    PrintStream file = null;
    try{
      file = new PrintStream(new File("save.txt"));
    } catch (FileNotFoundException e){
      System.out.println("Error saving file");
      e.printStackTrace();
    }
    for (String line : userAnswers) {
        file.println(line);
    }
    float percentage = (score * 100)/questionsCount;
    file.println(score + "," + questionsCount + "," + percentage);

  }

  private boolean determineSave() {
    Toolbox toolbox = new Toolbox();
    System.out.println("Save?");
    String choice = toolbox.readStringFromCmd();
    if (choice.equals("Y")) {
      System.out.println("Quiz will save");
      return true;
    } else if (choice.equals("N")) {
      System.out.println("Quiz will NOT save");
      return false;
    } else {
      System.out.println("Invalid choice");
      return determineSave();
    }
  }
}
