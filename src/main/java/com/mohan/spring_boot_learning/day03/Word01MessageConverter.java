package com.mohan.spring_boot_learning.day03;

public class Word01MessageConverter implements I01MessageConverter{
	@Override
	public String convertTo(String file) {
		return "<html>"+file+"</html>";
	}
	
	@Override
	public String getExtension() {
		return ".html";
	}
}
