package com.exponent.bankApplication.validation;

import java.util.Scanner;

public class Validation {

    static Scanner sc = new Scanner(System.in);

    public static long getAccountNumber() {

        long acNumber = (long) (Math.random() * Math.pow(10, 12));
        return acNumber;
    }

    public static long getcontactNumber() {

        System.out.println("Enter contact number: ");
        long number = sc.nextLong();

        if (number >= 6000000000L && number <= 9999999999L) {
            return number;
        } else {
            System.out.println("Invalid contact number");
            return getcontactNumber();
        }
    }
}
