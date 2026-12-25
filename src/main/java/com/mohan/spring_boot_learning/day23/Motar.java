package com.mohan.spring_boot_learning.day23;

public class Motar {
	private String power;

	public Motar(String power) {
		super();
		this.power = power;
	}

	public void setPower(String power) {
		this.power = power;
	}

	@Override
	public String toString() {
		return "Motar [power=" + power + "]";
	}
	
	
	
	
}
