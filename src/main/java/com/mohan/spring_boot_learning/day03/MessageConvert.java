package com.mohan.spring_boot_learning.day03;

public class MessageConvert {
	I01MessageConverter convert;
	
	public MessageConvert(I01MessageConverter convert) {
		this.convert = convert;
	}
	
	public String convert(String file) {
		return convert.convertTo(file);
	}
	
	public String getFileExtension() {
		return convert.getExtension();	}
	
	
}
