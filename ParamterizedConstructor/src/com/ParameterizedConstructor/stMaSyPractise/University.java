package com.ParameterizedConstructor.stMaSyPractise;

public class University {
	
    public void displayStudent(Student s) {
        System.out.println(s.rNo + " " + s.name + " " + s.address);
    }

    public void displayAllStudent(AllStudent all) {

        System.out.println(all.Nitin.rNo + " " +all.Nitin.name + " " +all.Nitin.address);
        System.out.println(all.Santosh.rNo + " " +all.Santosh.name + " " +all.Santosh.address);
        System.out.println(all.Pankaj.rNo + " " +all.Pankaj.name + " " +all.Pankaj.address);
    }
   
      public static void main(String[] args) {
            College c = new College();

        }
    }

