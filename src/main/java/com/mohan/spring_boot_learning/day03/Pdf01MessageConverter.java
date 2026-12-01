package com.mohan.spring_boot_learning.day03;

public class Pdf01MessageConverter implements I01MessageConverter{
	@Override
	public String convertTo(String file) {
		return "<pdf>"+file+"</pdf>";
	}
	
	@Override
	public String getExtension() {
		return ".pdf";
	}

}
