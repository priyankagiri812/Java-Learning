package com.account;

public class Account {
	
	private int accountNumber;
	private String accountHolder;
	private int balance;
	
	Account(int accountNumber,String accountHolder,int balance){
		System.out.println("Inside Constructer");
		this.accountNumber=accountNumber;
		this.accountHolder=accountHolder;
		this.balance=balance;
		System.out.printf("Details: %s %d %d ",accountHolder, accountNumber, balance).println();
	}
	
	void deposit(int a) {
		balance += a;
		System.out.println("Deposit-Current balance is "+balance);
	}
	
	void withdraw(int b) {
		balance -= b;
		System.out.println("Withdraw-Current balance is "+balance);
	}
	
	void setAccount(int accountNumber) {
		this.accountNumber=accountNumber;
		System.out.println(accountNumber);
	}
	
	void setAccountHolder(String accountHolder) {
		this.accountHolder=accountHolder;
		System.out.println(accountHolder);
	}
	
	void setBalance(int balance) {
		this.balance=balance;
		System.out.println(balance);
	}
	
	
	int getAccount() {
		return this.accountNumber;
	}

	String getAccountHolder() {
		return this.accountHolder;
	}
	
	int getBalance() {
		return this.balance;
	}
}
