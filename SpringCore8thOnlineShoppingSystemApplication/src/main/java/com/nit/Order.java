package com.nit;

public class Order {
	private int orderId;
	private Product product;
	private Payment payment;
	
	public Order() {
		super();
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	
	public void placeOrder() {
		System.out.println("Order Id: "+orderId);
		System.out.println("Product Details: "+product);
		payment.makePayment();
		System.out.println("Order placed successfully");
	}

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", product=" + product + ", payment=" + payment + "]";
	}
	
	
}
