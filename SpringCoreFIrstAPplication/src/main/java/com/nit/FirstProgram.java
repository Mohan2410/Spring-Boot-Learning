package com.nit;

public class FirstProgram {
	static {
		System.out.println("Class is loaded");
	}
	
	public FirstProgram() {
		System.out.println("Object created");
	}
	
	public void m1() {
		System.out.println("Non static m1 method executed");
	}
}
