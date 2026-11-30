package com.StaticVariableAcrossObject;

class Student
{
    int rollNo;
    String name;
    static String collegeName = "ABC College";

    Student(int r, String n)
    {
        rollNo = r;
        name = n;
    }

    void display()
    {
        System.out.println(rollNo + " " + name + " " + collegeName);
    }
}


