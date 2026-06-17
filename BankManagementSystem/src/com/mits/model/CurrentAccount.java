package com.mits.model;

public class CurrentAccount extends Account{
	final double overDraftAmount=5000;
	
	public CurrentAccount(int id, String name, Customer customer, double balance) {
		super(id, name, customer, balance);
	}
	
	@Override
	public boolean withdraw(double amount) {
		double bal=getBalance();
		if(bal-amount>=(-overDraftAmount))
		{
			bal-=amount;
			setBalance(bal);
			return true;
		}
		return false;
	}	
}
