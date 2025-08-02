package PolymorphismViaAbstraction;

	public class SBI extends Bank {
	    @Override
	    public String getBankName() {
	        return "State Bank of India";
	    }

	    @Override
	    public double getInterestRate() {
	        return 5.5;
	    }
	}

