package com.mohan.spring_boot_learning.day10;

public class Program02Debugging {
	
	int number = 10;
	
	public Program02Debugging(int number) {
		number = number;
	}
	
	public void display() {
		System.out.println("Number: "+number);
	}
	public static void main(String[] args) {
		Program02Debugging obj = new Program02Debugging(50);
		obj.display();
		
	}

}
