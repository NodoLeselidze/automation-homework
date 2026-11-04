package org.example;

public class Task3 {
    public static void main(String[] args) {

        int Passed = 0;
        int Failed = 0;

        int[] testResults = {1, 0, 1, 1, 0};

        for (int i = 0; i < testResults.length; i++) {
            if (testResults[i] == 1) {
                Passed++;
            } else {
                Failed++;
            }
        }
        System.out.println("Passed:" + Passed);
        System.out.println("Failed:" + Failed);
    }
}