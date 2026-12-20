package com.mohan.spring_boot_learning.day15;

public class SingleTonProgram {
	private static SingleTonProgram ref = null;
	
	private SingleTonProgram() {
		
	}
	
	public static SingleTonProgram getInstance() {
		if(ref == null) {
			System.out.println("Wait, I will create the object");
			try {
				Thread.sleep(5000);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		ref = new SingleTonProgram();
		return ref;
	}
	
}
