package com.account;

public class AccountRunner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account acc = new Account(124,"Omkar Giri",2500);
		
		acc.setAccountHolder("Priyanka Giri");
		acc.setAccount(136);
		acc.setBalance(1000);
		
		acc.getAccountHolder();
		acc.getAccount();
		acc.getBalance();
		
		acc.deposit(500);
		acc.withdraw(1000);
	}

}
