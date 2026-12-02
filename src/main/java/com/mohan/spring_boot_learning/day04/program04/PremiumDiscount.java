package com.mohan.spring_boot_learning.day04.program04;

public class PremiumDiscount implements DiscountStratergy{
	@Override
	public double calculateDiscount(double amount) {
		return amount * 0.10;
	}
	
}
