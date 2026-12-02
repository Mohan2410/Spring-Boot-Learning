package com.mohan.spring_boot_learning.day04;

public class MyApp {
	public static void main(String[] args) {
		Payment payment = new PhonePay();
		
		PaymentService service = new PaymentService(payment);
		
		service.makePayment(500);
	}
}
