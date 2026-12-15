package com.mohan.spring_boot_learning.day10;

public class Program01Debugging {
	
	public static int sum(int num1,int num2) {
		int result = num1 + num2;
		return result;
	}
	public static void main(String[] args) {
		Program01Debugging a1 = new Program01Debugging();
		Program01Debugging.sum(10,20);
	}
}
