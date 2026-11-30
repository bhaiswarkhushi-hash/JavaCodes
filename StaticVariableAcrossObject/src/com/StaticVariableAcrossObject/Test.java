package com.StaticVariableAcrossObject;

public class Test
{
    public static void main(String[] args)
    {
        Student s1 = new Student(101, "Khushi");
        Student s2 = new Student(102, "Rahul");
        Student s3 = new Student(103, "Priya");

        s1.display();
        s2.display();
        s3.display();
    }
}
