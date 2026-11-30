package com.AccessModifiers;

class DefaultTest {

    int i;
    String name;

    // Default parameterized constructor
    DefaultTest(int num, String studentName) {
        i = num;
        name = studentName;
        System.out.println("---Constructor called----");
    }

    // Default method
    void m1() {
        System.out.println("---Default method called---");
    }
}
