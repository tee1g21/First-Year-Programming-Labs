package lab6part3;

public abstract class Herbivore extends Animal {

    public Herbivore(String name, int age) {
        super(name, age);
    }

    public void eat(Food food) throws Exception{

        if (food instanceof Plant) {
            System.out.println(this.getName() + " is eating " + food.getName());
        } else if (food instanceof Meat){
            throw new Exception("Meat given to Herbivore: " + this.getName());
        }

    }
}
