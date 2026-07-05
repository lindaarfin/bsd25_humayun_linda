package org.example;


public class Main {
    public static void main(String[] args) {

        if (args.length > 0) {
            System.out.println("Hallo " + args[0]);
        } else {
            System.out.println("Kein Name übergeben");
        }
    }
}