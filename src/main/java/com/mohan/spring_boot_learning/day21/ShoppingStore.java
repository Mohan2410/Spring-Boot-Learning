package com.mohan.spring_boot_learning.day21;

import java.util.*;
import java.util.Map;
import java.util.Set;

public class ShoppingStore {
	private String storeName;
	private List<Product> products;
	private Set<String> paymentMethods;
	private Map<String, Supplier> suppliersDetails;
	
	
	public ShoppingStore() {
		super();
	}
	
	
	public ShoppingStore(String storeName, List<Product> products, Set<String> paymentMethods,
			Map<String, Supplier> suppliersDetails) {
		super();
		this.storeName = storeName;
		this.products = products;
		this.paymentMethods = paymentMethods;
		this.suppliersDetails = suppliersDetails;
	}


	public String getStoreName() {
		return storeName;
	}
	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}
	public List<Product> getProducts() {
		return products;
	}
	public void setProducts(List<Product> products) {
		this.products = products;
	}
	public Set<String> getPaymentMethods() {
		return paymentMethods;
	}
	public void setPaymentMethods(Set<String> paymentMethods) {
		this.paymentMethods = paymentMethods;
	}
	public Map<String, Supplier> getSuppliersDetails() {
		return suppliersDetails;
	}
	public void setSuppliersDetails(Map<String, Supplier> suppliersDetails) {
		this.suppliersDetails = suppliersDetails;
	}
	
	@Override
	public String toString() {
		return "ShoppingStore [storeName=" + storeName + ", products=" + products + ", paymentMethods=" + paymentMethods
				+ ", suppliersDetails=" + suppliersDetails + "]";
	}
	
	
}
