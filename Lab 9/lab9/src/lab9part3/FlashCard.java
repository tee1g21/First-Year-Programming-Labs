package lab9part3;

public class FlashCard {

  protected String question;
  protected String answer;

  public FlashCard(String question, String answer) {
    this.question = question;
    this.answer = answer;
  }

  public String getQuestion() {
    return question;
  }

  public String getAnswer() {
    return answer;
  }
}
