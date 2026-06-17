package com.mits.controller;

import java.util.HashMap;

import com.mits.model.Account;
import com.mits.model.CurrentAccount;
import com.mits.model.Customer;
import com.mits.model.SavingsAccount;

public class BankService {
	HashMap<Integer,Customer> customers=new HashMap<>();
	HashMap<Integer,Account> accounts=new HashMap<>();
	public void createCustomer(int id,String name)
	{
		Customer customer=new Customer(id, name);
		customers.put(id,customer);
		System.out.println("Customer created successfully...");
	}
	public void createAccount(int c_id, int a_id, String a_name, String type, double balance) {
		if(customers.containsKey(c_id))
		{
			if(type.equalsIgnoreCase("savings"))
			{
				Account account=new SavingsAccount(a_id, a_name, customers.get(c_id), balance);
				accounts.put(a_id,account);
				System.out.println("Savings Account Created Successfully...");
			}
			else 
			{
				if(type.equalsIgnoreCase("current"))
				{
					Account account=new CurrentAccount(a_id, a_name, customers.get(c_id), balance);
					accounts.put(a_id, account);
					System.out.println("Current Account Created Successfully...");
				}
				else
				{
					System.out.println("Invalid account type.");
				}
			}
		}
		else
		{
			System.out.println("Invalid customer id.");
		}
	}
	public void withdraw(int a_no, double amount) {
		if(accounts.containsKey(a_no))
		{
			Account account=accounts.get(a_no);
			boolean status=account.withdraw(amount);
			if(status)
			{
				System.out.println("Withdraw Successfull...\nYour current balance:"+account.getBalance());
			}
			else
			{
				System.out.println("Insufficient Balance.");
			}
		}
		else
		{
			System.out.println("Invalid account number.");
		}
	}
	public void deposit(int a_no, double amount) {
		if(accounts.containsKey(a_no))
		{
			Account account=accounts.get(a_no);
			account.deposit(amount);
			System.out.println("Deposit successfull...\nYour current balance:"+account.getBalance());
		}
		else
		{
			System.out.println("Invalid account number.");
		}
	}
	public void viewBalance(int a_no) {
		if(accounts.containsKey(a_no))
		{
			Account account=accounts.get(a_no);
			double balance=account.getBalance();
			System.out.println("Your balance:"+balance);
		}
		else
		{
			System.out.println("Invalid account number.");
		}
	}
	public void viewAccount(int a_no) {
		if(accounts.containsKey(a_no))
		{
			Account account=accounts.get(a_no);
			System.out.println(account);
			System.out.println("Customer details:"+account.getCustomer());
		}
		else
		{
			System.out.println("Invalid account number.");
		}
	}
//	public void viewCutomerDetails(int c_id) {
//		if(customers.containsKey(c_id))
//		{
//			Customer customer=customers.get(c_id);
//			System.out.println(customer);
//		}
//		else
//		{
//			System.out.println("Invalid customer details.");
//		}
//	}
}
