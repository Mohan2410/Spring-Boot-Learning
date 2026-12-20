package com.mohan.spring_boot_learning.day14;

public class Application2 {
	public void fetchObject() {
		Singleton obj2 = Singleton.getInstance();
		System.out.println(obj2.hashCode());
	}
}
