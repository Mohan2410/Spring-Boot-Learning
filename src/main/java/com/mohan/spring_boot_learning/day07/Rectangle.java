package com.mohan.spring_boot_learning.day07;

import java.lang.ref.Cleaner.Cleanable;

public class Rectangle {
	int length;
	int breadth;
	int area;
	
	
	
	public Rectangle(int length, int breadth) {
		super();
		this.length = length;
		this.breadth = breadth;
		area = length * breadth;
		
	}

	public void setBreadth(int breadth) {
		this.breadth = breadth;
	}
	
	//after clean up value should be
		public void cleanUp() {
			length = 0;
			breadth = 0;
			area = 0;
		}

		@Override
		public String toString() {
			return "Rectangle [length=" + length + ", breadth=" + breadth + ", area=" + area + "]";
		}
		
		
}