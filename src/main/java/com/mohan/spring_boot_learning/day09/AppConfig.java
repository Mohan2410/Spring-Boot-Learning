package com.mohan.spring_boot_learning.day09;

public class AppConfig {
	private static AppConfig obj = new AppConfig();
	
	private AppConfig() {
		System.out.println("AppConfig object is created");
	}
	
	public static AppConfig getInstance() {
		return obj;
	}
	
	public void display() {
		System.out.println("Application configuration loaded");
	}
}
