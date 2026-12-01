package com.mohan.spring_boot_learning.day03;

import java.util.Scanner;

public class MyAppConverter {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the content: ");
		String file = sc.nextLine();
		
		System.out.print("Select the format(word/pdf):");
		String type = sc.nextLine();
		
		I01MessageConverter converter = Message01Factory.factory(type);

		MessageConvert messageConvert = new MessageConvert(converter);

		String convertedContent = messageConvert.convert(file);

		String extension = messageConvert.getFileExtension();

		System.out.println("Converted Content: " + convertedContent);
		System.out.println("File Extension: " + extension);
	}
}
