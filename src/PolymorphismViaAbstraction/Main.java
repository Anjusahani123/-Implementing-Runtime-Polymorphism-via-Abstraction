package PolymorphismViaAbstraction;

	public class Main {
	    public static void main(String[] args) {
	        Bank bank;

	        // Runtime decision: SBI object assigned to Bank reference
	        bank = new SBI();
	        bank.displayBankDetails();  // SBI implementation is called

	        System.out.println("-------------------------");

	        // Runtime decision: HDFC object assigned to Bank reference
	        bank = new HDFC();
	        bank.displayBankDetails();  // HDFC implementation is called
	    }
	}

