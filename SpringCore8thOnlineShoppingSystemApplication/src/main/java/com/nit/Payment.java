package com.nit;

public class Payment{
	private String paymentMode;
	private Bank bank;
	
	public Payment() {
		super();
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public Bank getBank() {
		return bank;
	}

	public void setBank(Bank bank) {
		this.bank = bank;
	}
	
	public void makePayment() {
		System.out.println("Payment mode: "+paymentMode);
		
		bank.processPayment();
	}
}