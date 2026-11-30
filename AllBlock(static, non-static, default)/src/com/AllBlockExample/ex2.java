
package com.AllBlockExample;

class ex3 {

    static {
        System.out.println("---static block---");
    }

    {
        System.out.println("---non-static block---");
    }

    ex3() {
        System.out.println("---Default constructor---");
    }
}

public class ex2 {

    static {
        System.out.println("---static block---");
    }

    public static void main(String[] args) {
        System.out.println("start");
        new ex3();
    }
}