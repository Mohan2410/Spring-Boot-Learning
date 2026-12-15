package com.mohan.spring_boot_learning.day09;

public class Main {
	public static void main(String[] args) {
		AppConfig o1 = AppConfig.getInstance();
		AppConfig o2 = AppConfig.getInstance();
		AppConfig o3 = AppConfig.getInstance();
		
		o1.display();
		
		
		System.out.println(o1 == o2);
		System.out.println(o1 == o3);
	}
}
