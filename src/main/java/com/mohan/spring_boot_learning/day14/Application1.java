package com.mohan.spring_boot_learning.day14;

public class Application1 {
	public void fetchObject() {
		Singleton obj1 = Singleton.getInstance();
		System.out.println(obj1.hashCode());
	}
}
