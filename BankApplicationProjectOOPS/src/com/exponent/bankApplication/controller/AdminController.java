package com.exponent.bankApplication.controller;

import java.util.Scanner;
import com.exponent.bankApplication.service.RBI;
import com.exponent.bankApplication.serviceImpl.SBIImpl;

public class AdminController {
	
	public static void main(String[] args) {
		System.out.println("|---------------------------------------------------------------|");
		System.out.println("|                     WELCOME TO SBI BANK                       |");
		System.out.println("|---------------------------------------------------------------|");
		
		Scanner sc = new Scanner(System.in);
		boolean flag = true;   //local variable
		
		RBI rbi = new SBIImpl();
		
		//now the menu i want to define should be seen again and again to the user. so i'll use loop, i.e. while loop
		//while loop executes till the flag is true. once the flag becomes false, it wont execute
		while(flag) {
			System.out.println("|---------------------------------------------------------------|");
			System.out.println("|1: Create Account                                              |");
			System.out.println("|2: Show Account Details                                        |");
			System.out.println("|3: Show Account Balance                                        |");
			System.out.println("|4: Deposit Money                                               |");
			System.out.println("|5: Withdraw Money                                              |");
			System.out.println("|6: Update Account Details                                      |");
			System.out.println("|7: Exit                                                        |");
			System.out.println("|---------------------------------------------------------------|");
			System.out.println("|---------------------------------------------------------------|");
			System.out.println("Enter you choice between 1 to 7: ");
			//if user enters 1, in backend createAccount() method will be called, i.e. 7 options ke accross 7 methods hai
			// so to map my menu option against methods, i will use switch case. multiple option hai, hence using switch case
			
			int choice = sc.nextInt();
			switch(choice) {
			
			case 1:
				rbi.createAccount();
				break;
			case 2:
				rbi.showAccountDetails();
				break;
			case 3:
				rbi.showAccountBalance();
				break;
			case 4:
				rbi.depositMoney();
				break;
			case 5:
				rbi.withdrawMoney();
				break;
			case 6:
				rbi.updateAccountDetails();
				break;
			case 7:
				flag = false;
				break;
			default:
				System.out.println("You have entered wrong choice. Please enter your choice between 1 to 7.");
			}
		}
		System.out.println("Thank you for visiting. Please visit again....");
	}

}
