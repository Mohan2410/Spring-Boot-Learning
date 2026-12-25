package com.mohan.spring_boot_learning.day22;

public class PrinterTest {
	public static void main(String[] args) {
		Printer printer1 = Printer.getInstance();
		Printer printer2 = Printer.getInstance();
		Printer printer3 = Printer.getInstance();
		
		printer1.printDocument("Resume.pdf");
		printer2.printDocument("Adhar.pdf");
		printer3.printDocument("Pan.pdf");
		
		System.out.println(printer1 == printer2);
		System.out.println(printer2 == printer3);
		System.out.println(printer3 == printer1);
		
		System.out.println("Printer1 hashcode: "+printer1.hashCode());;
		System.out.println("Printer2 hashcode: "+printer2.hashCode());
		System.out.println("Printer3 hashcode: "+printer3.hashCode());
	}
}
