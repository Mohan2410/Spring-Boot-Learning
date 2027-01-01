package com.mohan.spring_boot_learning.day31.task9_2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("productBean")
@PropertySource("classpath:com/mohan/spring_boot_learning/day31/task9_2/product.properties")
@Scope("prototype")

public class Product {
	private int productid;
	private String productName;
	private double price;
	private int quantity;
	
	@Value("${productId}")
	public void setProductid(int productid) {
		this.productid = productid;
	}
	@Value("${productName}")
	public void setProductName(String productName) {
		this.productName = productName;
	}
	@Value("${productPrice}")
	public void setPrice(double price) {
		this.price = price;
	}
	@Value("${productQuantity}")
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public double calculateBill() {
		double totalBill = this.price * this.quantity;
		return totalBill;
	}
	
	public void displayProductDetails() {
		System.out.println("Product Id: "+productid);
		System.out.println("Product Name: "+productName);
		System.out.println("Product Price: "+price);
		System.out.println("Product Quantity: "+quantity);
	}
}
