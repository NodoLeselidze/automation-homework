package org.example;

public class Task4 {
    public static void main(String[] args) {

        String status = "New";

        switch(status) {
            case "New":
                System.out.println("Order received");
                break;

            case "Processing":
                System.out.println("Order is being prepared");
                break;


            case "Shipped":
                System.out.println("Order is on the way");
                break;

            case "Delivered":
                System.out.println("Order delivered");
                break;

            default:
                System.out.println("Unknow status");

        }

    }
}