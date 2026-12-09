package com.nit;

public class Customer {
	private String customerName;
	private Order order;
	
	public Customer() {
		super();
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}
	
	public void purchaseProduct() {
		System.out.println("Customer Name: "+customerName);
		order.placeOrder();
	}

	@Override
	public String toString() {
		return "Customer [customerName=" 
	+ customerName + ", order=" 
	+ order + "]";
	}
	
	
}
