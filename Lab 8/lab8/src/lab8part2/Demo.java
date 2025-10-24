package lab8part2;

import java.util.ArrayList;
import java.util.Collections;

public class Demo {

  public static void main(String[] args) {
    ArrayList<Animal> animals = new ArrayList<Animal>();

    animals.add(new Wolf("Skip", 5));
    animals.add(new Wolf("BigDog", 11));
    animals.add(new Wolf());
    animals.add(new Parrot(8));
    animals.add(new Parrot("Sandra", 18));
    animals.add(new Parrot("Squarker", 7));
    animals.add(new Elephant("Carnassa", 9));
    animals.add(new Elephant("Barnabus", 100));
    animals.add(new Elephant("Dred", 105));

    /**
     * Like an abstract class
     * differs as cannot contain method bodies
     * only contains method signatures
     */

    print(animals);
    Collections.sort(animals);
    print(animals);


  }

  private static void print(ArrayList<Animal> animals){
    for (Animal animal : animals) {
        System.out.println(animal.getName() + ", Age: " + animal.getAge());
    }
  }
}
