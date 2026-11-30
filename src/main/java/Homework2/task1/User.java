package Homework2.task1;

public class User {
    private String username;
    private String password;
    private int age;

    public void setUsername(String u) {
        username = u;
    }

    public void setPassword(String p) {
        password = p;
    }

    public void setAge(int a) {
        age = a;
    }

    public void validateUser() {
        if (!username.isEmpty() && password.length() >= 8 && age >= 18) {
            System.out.println("User validation passed");
        } else {
            System.out.println("User validation failed");
        }
    }
}