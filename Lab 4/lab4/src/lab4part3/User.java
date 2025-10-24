package lab4part3;

public class User {

    private String Username;
    private String UserType;
    private String Name;

    public User(String username, String userType, String name){
        Username = username;
        UserType = userType;
        Name = name;
    }

    public String getUsername(){
        return Username;
    }

    public String getUserType(){
        return UserType;
    }

    public String getName(){
        return Name;
    }

    public void setUserType(String userType){
        UserType = userType;
    }

}
