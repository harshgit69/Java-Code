package com.bank.core;

public class SavingAccount extends BankAccount{
	private double interestRate = 3;
	
	public SavingAccount(int accno, String custname, double balance, int phoneno) {
		super(accno,custname,balance,phoneno);
		System.out.println(" Saving");
	}
	public double applyInterest() {
		System.out.println("balance before applying interest: " + this.getBalance());
		this.setBalance((this.getBalance()  * this.interestRate)/100);
	
		return getBalance();
	}
	public void withdraw(double amount) {
		if( this.getBalance()>amount ) {
			this.setBalance(this.getBalance()- amount);
			System.out.println("IN SAVING BANK ACCOUNT CLASS");
			System.out.println("Updated Balance after Withdraw is "+ this.getBalance());
		}
		else {
			System.out.println("INSUFFICIENT BALANCE");
		}
}
}