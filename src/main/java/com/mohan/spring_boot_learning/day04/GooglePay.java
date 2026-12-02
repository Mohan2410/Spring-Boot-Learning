package com.mohan.spring_boot_learning.day04;

public class GooglePay implements Payment{
	@Override
	public void pay(double amount) {
		System.out.println("Payment using GooglePay");
	}
}
