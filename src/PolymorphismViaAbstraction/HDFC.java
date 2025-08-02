package PolymorphismViaAbstraction;
public class HDFC extends Bank {
	    @Override
	    public String getBankName() {
	        return "HDFC Bank";
	    }

	    @Override
	    public double getInterestRate() {
	        return 6.2;
	    }
	}
