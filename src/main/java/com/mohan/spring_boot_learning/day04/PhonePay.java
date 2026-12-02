package com.mohan.spring_boot_learning.day04;

public class PhonePay implements Payment{
	@Override
	public void pay(double amount) {
		System.out.println("Payment using PhonePay");
	}
}
