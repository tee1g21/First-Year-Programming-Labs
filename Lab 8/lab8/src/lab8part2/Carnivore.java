package lab8part2;

public abstract class Carnivore extends Animal {

  public Carnivore(String name, int age) {
    super(name, age);
  }

  public Carnivore() {
    super();
  }

  public void eat(Food food) throws Exception {

    if (food instanceof Meat) {
      System.out.println(this.getName() + " is eating " + food.getName());
    } else if (food instanceof Plant) {
      throw new Exception("Plant given to Carnivore: " + this.getName());
    }
  }
}
