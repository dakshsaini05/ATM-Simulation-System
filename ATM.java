package org.bankingapplication;

public class ATM {
	public static int total_transactions;
	
	static {
		total_transactions = 0;
		System.out.println("ATM System Initated");
	}
	
	public static void performTransaction(BankAccount account, String type, double amount) {
		switch(type.toLowerCase()) {
		
		case "withdraw":
			account.withdraw(amount);
			total_transactions++;
			break;
		
		case "deposit":
			account.deposit(amount);
			total_transactions++;
			break;
			
		default:
			System.out.println("Invalid Transaction Type");
		
		}
	}
	
	public static void main(String[] args) {
		
	}
}
