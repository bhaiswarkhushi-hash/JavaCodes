package com.AllBlockExample;

public class A {
	 {
	        x = 100;
	    }

	    int x = 50;

	    public static void main(String[] args) {
	        A a = new A();
	        System.out.println(a.x);
	    }

}

/* When we create an object of class A, Java executes the non-static block and the instance variable 
initialization in the order they are written in the class. First, the non-static block executes and 
assigns 100 to x. After that, int x = 50 executes and changes the value of x to 50. Therefore, when we 
print a.x, the output is 50 because the variable initialization happens after the non-static block and 
overwrites its value. */
