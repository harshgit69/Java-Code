package com.bank.core;

public class BankAccount{
	public int accno;
	private String custname;
	private double balance;
	private int phoneno;
	
	public BankAccount() {}
	BankAccount(int accno, String custname, double balance, int phoneno) {
		this.accno = accno;
		this.balance = balance;
		this.custname = custname;
		this.phoneno = phoneno;
	}
	public void deposit(double amount) {
		balance += amount;
		System.out.println("Updated Balance after Deposit is " +  balance);
	}
	public void withdraw(double amount) {
		if( balance>amount ) {
		balance -= amount;
		System.out.println("IN BANK ACCOUNT CLASS");
		System.out.println("Updated Balance after Withdraw is " +  balance);}
		else 
			System.out.println("INSUFFICIENT BALANCE");
		}
	public String getAccountSummary() {
		return "Account number : " + accno + "\n Customer Name : " + custname + "\n Balance :"
				+ balance + "Phone Number :" + phoneno;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
}
