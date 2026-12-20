package com.mohan.spring_boot_learning.day14;

public class Main {
	public static void main(String[] args) {
		Singleton s1 = Singleton.getInstance();
		Singleton s2 = Singleton.getInstance();
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		System.out.println(s1 == s2);
		
		
		System.out.println();
		
		Application1 app1 = new Application1();
		Application2 app2 = new Application2();
		
		app1.fetchObject();
		app2.fetchObject();
		
	}
}
