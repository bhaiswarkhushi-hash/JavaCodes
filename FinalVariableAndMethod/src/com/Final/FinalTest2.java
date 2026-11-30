package com.Final;

public class FinalTest2 {
	
	final int x;
	//without initializing if i want to solve my error
	//make one time constructor of a class
	public FinalTest2() {
		x = 400;
	}
	
	public void m1(final int i, int j) {   //for anyone to not change value of these parameterized variable, make those parameterized variables as final
//		i = 200;
//   	j = 300;
		System.out.println(i+" "+j);
	}
	
	public static void main(String[] args) {
		FinalTest2 ft = new FinalTest2();
		ft.m1(50, 60);
		
		final FinalTest2 ft1 = new FinalTest2();     //re-initializing again and again. But if i make the object as final, my memory won't be wasted
		//ft1 = new FinalTest2();
		//ft1 = new FinalTest2();
	}
}
