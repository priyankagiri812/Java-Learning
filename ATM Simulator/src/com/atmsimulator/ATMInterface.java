package com.atmsimulator;

public interface ATMInterface {

	//To verify the details of user
	public void verifyDetails(int atmnumber, int pin);
	
	//To check balance
	public void checkBalance();
	
	//To withdraw amount
	public void withdrawAmount(double withdraw);
	
	//To deposit amount
	public void depositAmount(double deposit);
	
	//To view transaction history
	public void viewTransactionHistory();
}
