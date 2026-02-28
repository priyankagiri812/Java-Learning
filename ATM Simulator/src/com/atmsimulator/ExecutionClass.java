package com.atmsimulator;

public class ExecutionClass {

	private int atmnumber;
	private int pin;
	private double balance;
	private double withdrawAmount;
	private double depositAmount;
	private String accountHolder;
	
	ExecutionClass(){

	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double getWithdraw() {
		return withdrawAmount;
	}

	public void setWithdraw(double withdraw) {
		this.withdrawAmount = withdraw;
	}

	public double getDeposit() {
		return depositAmount;
	}

	public void setDeposit(double deposit) {
		this.depositAmount = deposit;
	}


	public double getAtmnumber() {
		return atmnumber;
	}

	public void setAtmnumber(int atmnumber) {
		this.atmnumber = atmnumber;
	}

	public double getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}
	

	public String getAccountHolder() {
		return accountHolder;
	}

	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	
	

	
}
	
