package com.ParameterizedConstructor;

public class Logic {

    // Default constructor
    Logic() {
        System.out.println("-----Default constructor-----");
    }

    // One parameterized constructor
    Logic(int i) {
        System.out.println("---One Parameter Constructor---");
        System.out.println(i);
    }

    Logic(char c, String name) {
        System.out.println("---Two Parameterized constructor---");
        System.out.println(c + " " + name);
    }

    Logic(int j, String name, double d) {
        System.out.println("---Three Parameterized constructor---");
        System.out.println(j + " " + name + " " + d);
    }

    public static void main(String[] args) {

        Logic l = new Logic();
        Logic l1 = new Logic(107);
        Logic l2 = new Logic('K', "Khushi");
        Logic l3 = new Logic(73, "Kirti", 6786.56);
    }
}
