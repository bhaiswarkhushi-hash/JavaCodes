package com.AccessModifiers;

public class PrivateTest {

    private int i;
    private String name;

    // Private parameterized constructor
    private PrivateTest(int num, String studentName) {
        i = num;
        name = studentName;
        System.out.println("---Default constructor----");
    }

    // Private method
    private void m1() {
        System.out.println("----Private method----");
        PrivateTest pt = new PrivateTest(250, "Kirti");
        System.out.println(pt.i);
        System.out.println(pt.name);
    }

    public static void main(String[] args) {

        PrivateTest pt = new PrivateTest(50, "Khushi");
        System.out.println(pt.i);
        System.out.println(pt.name);

        pt.m1();
    }
}
