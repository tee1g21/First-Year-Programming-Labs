package lab8part2;

public abstract class Animal implements Comparable<Animal>{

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

  public int compareTo(Animal animal){
    if (Age > animal.getAge()) {
      return 1;
    } else if (Age < animal.getAge()) {
      return -1;
    } else {
      return 0;
    }
  }


}
