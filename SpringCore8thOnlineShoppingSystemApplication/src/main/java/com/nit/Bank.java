package com.nit;

public class Bank {
	private String bankName;
	
	public Bank() {
		super();
	}
	
	
	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	
	public void processPayment() {
		System.out.println("Payment process through: "+bankName);
	}
	@Override
	public String toString() {
		return "Bank [bankName=" + bankName + "]";
	}
	
	
}
	
