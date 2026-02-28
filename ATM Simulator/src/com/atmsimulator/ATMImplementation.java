package com.atmsimulator;

import java.util.HashMap;
import java.util.Map;

public class ATMImplementation implements ATMInterface {

	ExecutionClass details = new ExecutionClass();
	
	Map<Double, String> transactionHistory = new HashMap<>();
	
	@Override
	public void verifyDetails(int atmnumber, int pin) {
		if(atmnumber == 12345 && pin == 123) {
			System.out.println("Details verified successfully");
			checkBalance();
		}
		else {
			System.out.println("Invalid details");
		}
		
	}

	@Override
	public void checkBalance() {
		System.out.println("Your current balance is: "+details.getBalance());
		
	}

	@Override
	public void withdrawAmount(double withdraw) {
		if(withdraw > details.getBalance()) {
			System.out.println("Insufficient balance");
		}
		else {
			transactionHistory.put(withdraw, " Withdrawn Amount");
			details.setBalance(details.getBalance() - withdraw);
			System.out.println("Withdraw successful. Current balance is: "+details.getBalance());
		}
		
	}

	@Override
	public void depositAmount(double deposit) {
		transactionHistory.put(deposit, " Deposited Amount");
		details.setBalance(details.getBalance() + deposit);
		System.out.println("Deposit successful. Current balance is: "+details.getBalance());
		
	}

	@Override
	public void viewTransactionHistory() {
		// TODO Auto-generated method stub
		System.out.println("\nTransaction History:");
	    
		for (Map.Entry<Double, String> entry : transactionHistory.entrySet()) {
	        System.out.println(entry.getValue() + ": " + entry.getKey());
	    }
		
	}

}
