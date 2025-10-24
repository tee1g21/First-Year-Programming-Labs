package lab8part2;

public class Main {

  public static void main(String[] args) throws Exception {
    Wolf wolf1 = new Wolf("wolf", 3);
    Meat steak = new Meat("Steak");
    wolf1.eat(steak, 5);
    Wolf wolf2 = new Wolf();
    System.out.println("Wolf Created");





  }
}
