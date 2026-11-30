package com.toString.studentMgmtSystem.parametrizedMethod;

public class College {

    int collegeId;
    String collegeName;

    public void addStudent() {
        //data set
    	Student s = new Student();
        s.rNo = 101;
        s.name = "Khushi";
        s.address = "Pune";
        //data received
        University u = new University();
        u.displayStudent(s);
    }

    public void addAllStudent() {
    	
    	AllStudent all = new AllStudent();
        all.Nitin.rNo = 102;
        all.Nitin.name = "Nitin";
        all.Nitin.address = "Mumbai";

        all.Santosh.rNo = 103;
        all.Santosh.name = "Santosh";
        all.Santosh.address = "Pune";

        all.Pankaj.rNo = 104;
        all.Pankaj.name = "Pankaj";
        all.Pankaj.address = "Nashik";
        
        University u = new University();
        u.displayAllStudent(all);

    }

}
