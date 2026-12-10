package com.exponent.bankApplication.serviceImpl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.exponent.bankApplication.model.Account;

public class FileOperations {
	
	public static void saveAccountDetails(Account ac) throws IOException{
		
		//we have to store data in file for which we'll use the class called FileWriter
		FileWriter filewriter = new FileWriter("account.txt", true);
		BufferedWriter bufferwriter = new BufferedWriter(filewriter); //we have to tell it exactly inside which file we are supposed to write
		                                                              //hence, we have to pass the ref of filewriter to it  
		//what do we have to write in this file? Account details obviously.
		//SBI class ke andar, there's an obj of account, we have to take that obj inside fileOperation class, inside which there's a method saveAccDetails. How many ways we can use to send it?
		//parameterized method se we can. so BufferedWriter provides us a method named write with the help of which we r writing
		bufferwriter.write(ac.getAccountNumber()+" "+ac.getName()+" "+ac.getAadharcardNumber()+" "+ac.getPancard()+" "+ac.getContact()+" "+ac.getEmail()+" "+ac.getAccountBalance()+" ");
		bufferwriter.newLine();
		bufferwriter.close();
		System.out.println("Account Details Added....!");
		;
	}
	//to read data details from file
	public static void getAllAccounts() throws IOException {
		FileReader filereader = new FileReader("account.txt"); 
		BufferedReader bufferReader = new BufferedReader(filereader);
		//the data inside file is in string format
		String data = bufferReader.readLine();
		System.out.println("|================================================|");
		System.out.println("|               All Account Details              |");
		System.out.println("|================================================|");
		
		while(data!=null) {
			System.out.println(data);
		}
		
	}

}
