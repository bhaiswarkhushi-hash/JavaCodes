package com.AccessModifiers;

public class PublicTest {

    public int i;
    public String name;

    public PublicTest(int num, String studentName) {
        i = num;
        name = studentName;
    }

    public void m1() {
        System.out.println("-----Public method called----");
    }

    public static void main(String[] args) {

        PublicTest pt = new PublicTest(100, "Rahul");
        System.out.println(pt.i);
        System.out.println(pt.name);

        pt.m1();
    }
}
