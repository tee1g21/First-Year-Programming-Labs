package lab6part3;

public abstract class Animal {

    protected String Name;
    protected int Age;

    public Animal(String name, int age){
        this.Name = name;
        this.Age = age;
    }

    public abstract void makeNoise();

    public abstract void eat(Food food) throws Exception;

    public String getName(){
        return Name;
    }

    public Integer getAge(){
        return Age;
    }

}
