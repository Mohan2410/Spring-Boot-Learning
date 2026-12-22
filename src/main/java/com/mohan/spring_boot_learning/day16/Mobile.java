package com.mohan.spring_boot_learning.day16;

public class Mobile {
	private String mobileName;
	private double mobilePrice;
	private Battery battery;
	
	
	
	public void setMobileName(String mobileName) {
		this.mobileName = mobileName;
	}
	public void setMobilePrice(double mobilePrice) {
		this.mobilePrice = mobilePrice;
	}
	public void setBattery(Battery battery) {
		this.battery = battery;
	}
	@Override
	public String toString() {
		return "Mobile [mobileName=" + mobileName + ", mobilePrice=" + mobilePrice + ", battery=" + battery + "]";
	}
	
	
	
}
