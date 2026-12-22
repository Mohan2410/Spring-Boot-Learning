package com.mohan.spring_boot_learning.day16;

public class Battery {
	private String batteryType;
	private int capacity;
	
	public void setBatteryType(String batteryType) {
		this.batteryType = batteryType;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	@Override
	public String toString() {
		return "Battery [batteryType=" + batteryType + ", capacity=" + capacity + "]";
	}
	
	
	
}
