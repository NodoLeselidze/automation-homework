package Homework2.task2;

public class Main {
    public static void main(String[] args){
        Admin admin = new Admin();
        admin.username = "nodo";
        admin.email = "nodo@gmail.com";
        admin.displayUserInfo();
        admin.deleteUser("nodo");
    }
}
