package com.mohan.spring_boot_learning.day03;

public class Message01Factory {
	public static I01MessageConverter  factory(String type) {
		if(type.equalsIgnoreCase("word")) {
			return new Word01MessageConverter();
		}else if(type.equalsIgnoreCase("pdf")) {
			return new Pdf01MessageConverter();
		}else {
			throw new IllegalArgumentException("Invalid converter type: "+type);
		}
	}
}
