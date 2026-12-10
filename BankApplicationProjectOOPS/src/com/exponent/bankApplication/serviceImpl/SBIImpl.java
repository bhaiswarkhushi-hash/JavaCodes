package com.exponent.bankApplication.serviceImpl;

import java.util.Scanner;

import com.exponent.bankApplication.model.Account;
import com.exponent.bankApplication.service.RBI;
import com.exponent.bankApplication.validation.Validation;

public class SBIImpl implements RBI {

    Scanner sc = new Scanner(System.in);

    Account ac = new Account();

    @Override
    public void createAccount() {

    	ac.setAccountNumber(Validation.getAccountNumber());
    	System.out.println("Your Account Number is: " + ac.getAccountNumber());

        System.out.println("Enter your Name ");
        //sc.nextLine();
        ac.setName(sc.nextLine());

        System.out.println("Enter your aadhar card number ");
        ac.setAadharcardNumber(sc.next());

        System.out.println("Enter your pan card number ");
        ac.setPancard(sc.next());

        ac.setContact(Validation.getcontactNumber());

        System.out.println("Enter your Email Id ");
        ac.setEmail(sc.next());

        System.out.println("Enter the amount to open your Account ");
        ac.setAccountBalance(sc.nextDouble());

        try {
        	FileOperations.saveAccountDetails(ac);
		}
        catch (Exception e) {
        	e.printStackTrace();
		}
       
        System.out.println("Account created successfully");

    }


@Override
public void showAccountDetails() {
    System.out.println("Enter your account number:");
    long accountNumber = sc.nextLong();

    if (accountNumber == ac.getAccountNumber()) {

        System.out.println("|--------------------|--------------------------------|--------------------|-----------------|-----------------|---------------------------|----------|");
        System.out.println("| Account Number     | Name                           | Aadhar Number      | PAN Number      | Contact         | Email                     | Balance  |");
        System.out.println("|--------------------|--------------------------------|--------------------|-----------------|-----------------|---------------------------|----------|");

        System.out.println("| " + ac.getAccountNumber()
                + "       | " + ac.getName()
                + "                | " + ac.getAadharcardNumber()
                + "          | " + ac.getPancard()
                + "      | " + ac.getContact()
                + "      | " + ac.getEmail()
                + "          | " + ac.getAccountBalance()
                + "   |");

        System.out.println("|--------------------|--------------------------------|--------------------|-----------------|-----------------|---------------------------|----------|");

    } else {
        System.out.println("Account doesn't exist");
    }
}



    @Override
    public void showAccountBalance() {

        System.out.println("Enter your Account Number ");
        long accNo = sc.nextLong();

        if(accNo == ac.getAccountNumber()) {

            System.out.println("Current Account Balance " + ac.getAccountBalance());

        } else {

            System.out.println("Account doesn't exist");

        }

    }

    @Override
    public void withdrawMoney() {

        System.out.println("Enter your Account Number ");
        long accNo = sc.nextLong();

        if(accNo == ac.getAccountNumber()) {

            System.out.println("Enter the amount to withdraw: ");
            double amount = sc.nextDouble();

            if(amount > 0 && amount <= ac.getAccountBalance()) {

                ac.setAccountBalance(ac.getAccountBalance() - amount);

                System.out.println("Amount withdrawn successfully: " + amount);
                System.out.println("Remaining Balance: " + ac.getAccountBalance());

            } else {

                System.out.println("Invalid amount entered. Please enter a valid amount");

            }

        } else {

            System.out.println("Account doesn't exist");

        }

    }

    @Override
    public void depositMoney() {

        System.out.println("Enter your Account Number ");
        long accNo = sc.nextLong();

        if(accNo == ac.getAccountNumber()) {

            System.out.println("Enter the amount to deposit: ");
            double amount = sc.nextDouble();

            if(amount > 0) {

                ac.setAccountBalance(ac.getAccountBalance() + amount);

                System.out.println("Amount deposited successfully: " + amount);
                System.out.println("New Updated Balance: " + ac.getAccountBalance());

            } else {

                System.out.println("Invalid amount entered. Please enter a valid amount");

            }

        } else {

            System.out.println("Account doesn't exist");

        }

    }

    @Override
    public void updateAccountDetails() {

        System.out.println("Enter your Account Number ");
        long accNo = sc.nextLong();

        if(accNo == ac.getAccountNumber()) {

            System.out.println("1: Update Name");
            System.out.println("2: Update Aadhar Card Number");
            System.out.println("3: Update PAN Card Number");
            System.out.println("4: Update Contact Number");
            System.out.println("5: Update Email Id");
            System.out.println("Enter your choice ");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:

                System.out.println("Enter your new Name ");
                sc.nextLine();
                ac.setName(sc.nextLine());
                break;

            case 2:

                System.out.println("Enter your new Aadhar Card Number ");
                ac.setAadharcardNumber(sc.next());
                break;

            case 3:

                System.out.println("Enter your new PAN Card Number ");
                ac.setPancard(sc.next());
                break;

            case 4:

                ac.setContact(Validation.getcontactNumber());
                break;

            case 5:

                System.out.println("Enter your new Email Id ");
                ac.setEmail(sc.next());
                break;

            default:

                System.out.println("Invalid choice");

            }

        } else {

            System.out.println("Account doesn't exist");

        }

    }

}
