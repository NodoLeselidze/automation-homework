package Homework2.task1;

public class Main {

    public static void main(String[] args) {
        User firstUser = new User();
        firstUser.setUsername("nodo");
        firstUser.setPassword("nodo123");
        firstUser.setAge(21);
        firstUser.validateUser();

        User secondUser = new User();
        secondUser.setUsername("nodo");
        secondUser.setPassword("nodo12344444");
        secondUser.setAge(21);
        secondUser.validateUser();
    }
}