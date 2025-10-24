package lab8part1;

public abstract class Animal {

  protected String Name;
  protected int Age;

  public Animal(String name, int age) {
    this.Name = name;
    this.Age = age;
  }

  public Animal() {
    this("newborn", 0);
  }

  public abstract void makeNoise();

  public abstract void eat(Food food) throws Exception;

  public void eat(Food food, int number) {
    for (int i = 0; i < number; i++) {
      System.out.println("Feeding " + food.getName() + " " + (i + 1) + " times.");
    }
  }

  public String getName() {
    return Name;
  }

  public Integer getAge() {
    return Age;
  }
}
