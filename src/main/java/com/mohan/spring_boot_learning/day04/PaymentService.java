package com.mohan.spring_boot_learning.day04;

public class PaymentService {
//	GooglePay payment = new GooglePay();
//	
//	public void makePayment(double amount) {
//		payment.pay(amount);
//	}
//	
	//now a user switch from googlepay service to the PhonePe payment service
	
//	PhonePay payment = new PhonePay();
//	
//	public void makePayment(double amount) {
//		payment.pay(amount);
//	}
	
	//now a user switch from PhonePay service to the Paytm payment service
	//so, this issue will be occour continuously while switching
	
	/*
	 * So, the solution is instead of referring to the class refer to the ind=terface
	 * */
	
	Payment payment;
	
	public PaymentService(Payment payment) {
		this.payment = payment;
	}

	public void makePayment(double amount) {
		payment.pay(amount);
	}
}
