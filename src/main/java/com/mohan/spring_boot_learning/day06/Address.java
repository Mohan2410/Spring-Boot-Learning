package com.mohan.spring_boot_learning.day06;

public class Address {
	private int houseNumber;
	private String street;
	private String city;
	private String state;
	private int pincode;
	
	
	public Address(int houseNumber, String street, String city, String state, int pincode) {
		super();
		this.houseNumber = houseNumber;
		this.street = street;
		this.city = city;
		this.state = state;
		this.pincode = pincode;
	}
	@Override
	public String toString() {
		return "\n"
				+ "House Number: =" + houseNumber
				+ ", \nstreet=" + street
				+ ", \ncity=" + city
				+ ", \nstate=" + state
				+ ", \npincode=" + pincode + "]";
	}
	
	
	
	
	
	
	
}
