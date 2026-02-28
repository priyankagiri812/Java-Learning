package com.atmsimulator;

import java.util.Scanner;

public class ATMRunner {

	public static void main(String args[]) {
	
	ATMInterface atm = new ATMImplementation();
	
	//To take input from user
	Scanner sc = new Scanner(System.in);
	System.out.println("\n***Welcome to ATM Simulator***");
	System.out.print("Enter your ATM number: ");
	int atmnumber = sc.nextInt();
	
	System.out.print("Enter your PIN: ");
	int pin = sc.nextInt();
	
	if(atmnumber == 12345 && pin == 123) {
		System.out.println("Details verified successfully");
		while(true) {
			System.out.println("1. Withdraw");
			System.out.println("2. Deposit");
			System.out.println("3. Check Balance");
			System.out.println("4. View Transaction History");
			System.out.println("5. Exit");
			System.out.print("Choose an option: ");
			int option = sc.nextInt();
			
			if(option==1) {
				System.out.print("Enter amount to withdraw: ");
				double withdrawAmount = sc.nextDouble();
				atm.withdrawAmount(withdrawAmount);
			}
			else if(option==2) {
				System.out.print("Enter amount to deposit: ");
				double depositAmount = sc.nextDouble();
				atm.depositAmount(depositAmount);
			}
			else if(option==3) {
				atm.checkBalance();
			}
			else if(option==4) {
				atm.viewTransactionHistory();
				
			}
			else if(option==5) {
				System.out.println("Thank you for using ATM Simulator. Goodbye!");
				break;
			}
			else {
				System.out.println("Invalid option. Please try again.");
			}
		}
	}
	else {
		System.out.println("Invalid details");
		System.exit(0);
	}
		
}
	
}
