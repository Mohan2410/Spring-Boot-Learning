package com.mohan.spring_boot_learning.day11;

class Chip{
	String producer;
	String power;
	
	public Chip() {
		super();
		// TODO Auto-generated constructor stub
	}
	public void setProducer(String producer) {
		this.producer = producer;
	}
	public void setPower(String power) {
		this.power = power;
	}
	@Override
	public String toString() {
		return "Chip [producer=" + producer + ", power=" + power + "]";
	}
	
	
	
}
