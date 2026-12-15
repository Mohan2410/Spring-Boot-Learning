package com.mohan.spring_boot_learning.day08;



public class A {
	int a;
	
	public A() {
		System.out.println("Constructor executed");
	}

	public int getA() {
		return a;
	}

	public void setA(int a) {
		System.out.println("Setter method executed");
		this.a = a;
	}
	
	public void init() {
		System.out.println("one time configuration is done");
	}
	
	public void destroy() {
		System.out.println("All destroy is closed");
	}

	@Override
	public String toString() {
		return "A [a=" + a + "]";
	}
	
	
	

}
