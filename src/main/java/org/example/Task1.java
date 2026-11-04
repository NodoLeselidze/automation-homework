package org.example;

public class Task1 {
    public static void main(String[] args) {

        double price = 115;

        if (price >= 100) {
            price = price - price * 0.1;
        }
        System.out.println(price);
    }
}

