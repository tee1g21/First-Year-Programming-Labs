package lab6part1;

public class Main {

    public static void main(String[] args){
        Wolf wolf = new Wolf("wolf", 3);
        Parrot parrot = new Parrot("Polly", 5);

        wolf.makeNoise();
        parrot.makeNoise();

        System.out.println(wolf.getName() + " " + wolf.getAge());
        System.out.println(parrot.getName() + " " + parrot.getAge());

        Meat meat = new Meat("Steak");
        Plant plant = new Plant("Lettuce");

        System.out.println(meat.getName());
        System.out.println(plant.getName());

    }

}
