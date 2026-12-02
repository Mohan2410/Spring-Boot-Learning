package com.mohan.spring_boot_learning.day04.program04;

public class Main {
	public static void main(String[] args) {
		DiscountStratergy stratergy = new PremiumGoldDIscount();
		
		DiscountService service = new DiscountService(stratergy);
		
		double discount = service.applyDiscount(2000);
		System.out.println("Discount: "+discount);
		
	}
}
