package org.bankingapplication;

public class BankDriver {
	public static void main(String[] args) {
		BankAccount ba = new SavingsAccount("9983828", "Daksh", 10000.00);
		ATM.performTransaction(ba, "withdraw", 200);
		
		ba.displayBalance();
		
		System.out.println("---------------------");
		
		ATM.performTransaction(ba, "deposit", 1000.00);
		
		ba.displayBalance();
		
		System.out.println("Total Transactions ::"+ATM.total_transactions);
	}
}
