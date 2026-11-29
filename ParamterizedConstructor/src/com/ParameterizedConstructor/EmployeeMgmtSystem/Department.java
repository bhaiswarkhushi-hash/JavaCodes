package com.ParameterizedConstructor.EmployeeMgmtSystem;

public class Department {

    Department() {
        // create 4 employee objects using the parameterized constructor
        Employee e1 = new Employee(201, "Rahul", "IT", 45000.0, 3);
        Employee e2 = new Employee(202, "Priya", "HR", 52000.0, 5);
        Employee e3 = new Employee(203, "Amit", "Finance", 48000.0, 4);
        Employee e4 = new Employee(204, "Sneha", "Testing", 40000.0, 2);
        Employee e5 = new Employee(205, "Karan", "Development", 60000.0, 6);

        System.out.println("----- Employee Details -----");

        System.out.println(e1.eid + " " + e1.name + " " + e1.department + " " + e1.salary + " " + e1.experience);
        System.out.println(e2.eid + " " + e2.name + " " + e2.department + " " + e2.salary + " " + e2.experience);
        System.out.println(e3.eid + " " + e3.name + " " + e3.department + " " + e3.salary + " " + e3.experience);
        System.out.println(e4.eid + " " + e4.name + " " + e4.department + " " + e4.salary + " " + e4.experience);
        System.out.println(e5.eid + " " + e5.name + " " + e5.department + " " + e5.salary + " " + e5.experience);
    }
}