package lab4part3;

import java.util.Iterator;

public class Main {

    public static void main(String[] args){
        UserGroup users = new UserGroup();
        users.addSampleData();

        UserGroup administrators = new UserGroup();

        Iterator<User> iterator = users.getUserIterator();

        while (iterator.hasNext()){
            if (iterator.next().getUserType().equals("admin")){
                administrators.addUser(iterator.next());
            }
        }

        administrators.printUsernames();

        administrators.getUser(administrators.getUsers().size() - 1).setUserType("user");
        users.printUsernames();
        administrators.printUsernames();
    }


}
