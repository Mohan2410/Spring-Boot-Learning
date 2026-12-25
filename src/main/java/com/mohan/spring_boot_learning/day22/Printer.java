package com.mohan.spring_boot_learning.day22;

public class Printer {
	private static Printer printer = null;
	
	private Printer() {
		System.out.println("Printer Object Created successfully");
	}
	
	public static Printer getInstance() {
		if(printer == null) {
			printer = new Printer();
		}
		return printer;
	}
	
	public void printDocument(String documentName) {
		System.out.println("Printing document: "+documentName);
	}
}
