package com.mohan.spring_boot_learning.day04.program04;

public class DiscountService {
	DiscountStratergy stratergy;
	
	public DiscountService(DiscountStratergy stratergy) {
		this.stratergy = stratergy;
	}
	
	public double applyDiscount(double amount) {
		return stratergy.calculateDiscount(amount);
	}
}	
