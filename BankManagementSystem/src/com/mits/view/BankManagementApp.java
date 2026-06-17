package com.mits.view;

import java.util.Scanner;
import com.mits.controller.BankService;

public class BankManagementApp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		BankService bank=new BankService();
		int service;
		do {
		System.out.println("**********************\n"+
		"Select the service\n"+
		"1.Create Customer\n"+
		"2.Create Account\n"+
		"3.Withdraw\n"+
		"4.Deposit\n"+
		"5.View Balance\n"+
		"6.View Account\n"+
		"7.Exit\n"+
		"************************");
		service=sc.nextInt();
		switch(service)
		{
		case 1:{
			System.out.println("Enter id:");
			int id=sc.nextInt();
			System.out.println("Enter name:");
			String name=sc.next();
			bank.createCustomer(id,name);
			break;
		}
		case 2:{
			System.out.println("Enter customer id:");
			int c_id=sc.nextInt();
			System.out.println("Enter Account id:");
			int a_id=sc.nextInt();
			System.out.println("Enter Account name:");
			String a_name=sc.next();
			System.out.println("Enter Account type:");
			String type=sc.next();
			System.out.println("Enter balance:");
			double balance=sc.nextDouble();
			bank.createAccount(c_id,a_id,a_name,type,balance);
			break;
		}
		case 3:{
			System.out.println("Enter account number:");
			int a_no=sc.nextInt();
			System.out.println("Enter amount to withdraw:");
			double amount=sc.nextDouble();
			bank.withdraw(a_no,amount);
			break;
		}
		case 4:{
			System.out.println("Enter account number:");
			int a_no=sc.nextInt();
			System.out.println("Enter amount to deposit");
			double amount=sc.nextDouble();
			bank.deposit(a_no,amount);
			break;
		}
		case 5:{
			System.out.println("Enter account number:");
			int a_no=sc.nextInt();
			bank.viewBalance(a_no);
			break;
		}
		case 6:{
			System.out.println("Enter account number:");
			int a_no=sc.nextInt();
			bank.viewAccount(a_no);
			break;
		}
		case 7:{
			System.out.println("Thank you for using BankServices\nByeeeeeee..........");
			break;
		}
		default:{
			System.out.println("Invalid services.");
		}
		}	
	}while(service!=7);
		sc.close();
	}

}
