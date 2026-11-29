package com.ParameterizedConstructor;

public class ParamConsMain {
	
	public static void main(String[] args) {
		
		Student s = new Student(30, "Rohit", "Ravet", 45.7, 9876543210L, 'R');
		System.out.println("-----Student Details------");
	    System.out.println(s.rno);
	    System.out.println(s.name);
	    System.out.println(s.address);
	    System.out.println(s.marks);
	    System.out.println(s.contact);
	    System.out.println(s.grade);
	    
	    
	    Employee e = new Employee(456, "Manish", 45673.85);
	    System.out.println("-----Employee Details-----");
	    System.out.println(e.eid);
	    System.out.println(e.ename);
	    System.out.println(e.salary);
	}

}
