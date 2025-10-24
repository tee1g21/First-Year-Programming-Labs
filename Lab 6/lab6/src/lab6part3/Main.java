package lab6part3;

public class Main {

    public static void main(String[] args) throws Exception {
        Wolf wolf = new Wolf("wolf", 3);
        Parrot parrot = new Parrot("Polly", 5);

        wolf.makeNoise();
        parrot.makeNoise();

        System.out.println(wolf.getName() + " " + wolf.getAge());
        System.out.println(parrot.getName() + " " + parrot.getAge());

        Meat meat = new Meat("Steak");
        Plant plant = new Plant("Lettuce");

        wolf.eat(plant);
        parrot.eat(meat);

        System.out.println("============");

        Elephant elephant = new Elephant("Ellie", 68);

        try{
            elephant.eat(meat);
            wolf.eat(plant);
        } catch (Exception e){
            System.err.println(e);
        }






    }

}
