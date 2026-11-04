package org.example;

public class Task2 {
    public static void main(String[] args) {

        String correctName = "Nodo123";
        String correctPassword = "12345";

        String username = "Nodo123";
        String password = "12345";

        if (correctName == username && correctPassword == password){
            System.out.println("Login successful");
        }else {
            System.out.println("Invalid username or password");
        }
    }
}
