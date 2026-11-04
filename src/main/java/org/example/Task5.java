package org.example;

public class Task5 {
    public static void main(String[] args) {

        String text = "sentence";

        int count = 0;



        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        System.out.println(count);


        for (int i=0; i<text.length(); i++){
            if (text == "aeiou") {
                count++;
            }
        }

        int length = text.length();
        System.out.println(length);


        if (length % 2 == 0) {
            System.out.println("ლუწი");
        } else {
            System.out.println("კენტი");
        }
    }
}