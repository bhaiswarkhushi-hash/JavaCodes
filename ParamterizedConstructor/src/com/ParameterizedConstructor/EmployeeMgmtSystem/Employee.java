package com.ParameterizedConstructor.EmployeeMgmtSystem;

public class Employee {
    int eid;
    String name;
    String department;
    double salary;
    int experience;
    // Parameterized constructor
    Employee(int empId, String empName, String empDepartment, double empSalary, int empExperience) {

        eid = empId;
        name = empName;
        department = empDepartment;
        salary = empSalary;
        experience = empExperience;
    }
}