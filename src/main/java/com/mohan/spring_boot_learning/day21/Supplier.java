package com.mohan.spring_boot_learning.day21;

public class Supplier {
	private int suplierId;
	private String supplierName;
	private double price;
	
	public Supplier() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public int getSuplierId() {
		return suplierId;
	}
	public void setSuplierId(int suplierId) {
		this.suplierId = suplierId;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Supplier [suplierId=" + suplierId + ", supplierName=" + supplierName + ", price=" + price + "]";
	}
	
	
	
}
