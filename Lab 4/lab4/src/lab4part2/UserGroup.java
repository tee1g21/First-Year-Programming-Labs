package lab4part2;

import java.util.ArrayList;

public class UserGroup {

    private ArrayList<User> users;

    public UserGroup(){
        users = new ArrayList<User>();
    }

    public ArrayList<User> getUsers(){
        return  users;
    }

    public void addSampleData(){
        User user0 = new User("adm", "admin", "Admin");
        User user1 = new User("fj3", "user", "Francis");
        User user2 = new User("gh7", "user", "George");
        User user3 = new User("pf4", "user", "Peter");
        User user4 = new User("ji8", "user", "John");
        User user5 = new User("dt6", "user", "Dave");
        User user6 = new User("st5", "user", "Sam");
        User user7 = new User("ae2", "user", "Abbie");
        User user8 = new User("n3rd", "editor", "Henry");
        User user9 = new User("l4zy", "editor", "Lucy");

        users.add(user0);
        users.add(user1);
        users.add(user2);
        users.add(user3);
        users.add(user4);
        users.add(user5);
        users.add(user6);
        users.add(user7);
        users.add(user8);
        users.add(user9);

    }

    public User getUser(Integer i){
        return users.get(i);
    }

    public  void printUsernames(){
        for (User user: users) {
            System.out.println(user.getUsername() + " " + user.getUserType());
        }
    }



}
