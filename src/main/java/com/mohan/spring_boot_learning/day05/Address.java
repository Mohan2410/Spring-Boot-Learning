package com.mohan.spring_boot_learning.day05;

public class Address {
	String city;
	int pincode;
	
	public Address() {
		super();
	}
	

	public Address(String city, int pincode) {
		super();
		this.city = city;
		this.pincode = pincode;
	}


	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	@Override
	public String toString() {
		return "Address [city=" + city + ", pincode=" + pincode + "]";
	}
	
	
}
