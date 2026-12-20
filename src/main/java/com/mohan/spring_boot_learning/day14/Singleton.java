package com.mohan.spring_boot_learning.day14;

public class Singleton {
	private static Singleton instance;
	
	private Singleton() {
		System.out.println("Object is created");
	}
	
	public static Singleton getInstance() {
		if(instance == null) {
			instance = new Singleton();
		}
		return instance;
	}
}
