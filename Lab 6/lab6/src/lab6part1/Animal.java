package lab6part1;

public class Animal {

    protected String Name;
    protected int Age;

    protected Animal(String name, int age){
        this.Name = name;
        this.Age = age;
    }

    public String getName(){
        return Name;
    }

    public int getAge(){
        return Age;
    }

}
