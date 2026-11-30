package Homework2.task2;

public class Admin extends User{

    public void deleteUser(String username) {
        if (!username.isEmpty()) {
            System.out.println("User deleted " + username);
        } else {
            System.out.println("Invalid username");
        }
    }
}
