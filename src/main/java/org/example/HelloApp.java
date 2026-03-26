package org.example;

public class HelloApp {
    public static void main(String[] args){
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Case 2: Arguments provided
        StringBuilder names = new StringBuilder();

        // Enhanced for loop to iterate through args
        for (String name : args) {
            // Add comma only if it's not the first element
            if (names.length() > 0) {
                names.append(", ");
            }
            names.append(name);
        }

        // Print final greeting
        System.out.println("Hello, " + names.toString() + "!");
    }}