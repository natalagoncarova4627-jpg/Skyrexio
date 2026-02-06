package org.example;

public class Main {
    // В классической Java метод main ОБЯЗАТЕЛЬНО должен принимать (String[] args)
    public static void main(String[] args) {

        System.out.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}
