package PolymorphismViaAbstraction;

	public abstract class Bank {
	    public abstract String getBankName();
	    public abstract double getInterestRate();

	    public void displayBankDetails() {
	        System.out.println("Bank Name: " + getBankName());
	        System.out.println("Interest Rate: " + getInterestRate() + "%");
	    }
	}

