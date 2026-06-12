package com.msproject2.model;

public class Order {
	
	private int id;
	private int customer_id;
	private String product;
	private String amount;
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public int getCustomer_id() {
		return customer_id;
	}
	
	public void setCustomer_id(int customer_id) {
		this.customer_id = customer_id;
	}
	
	public String getProduct() {
		return product;
	}
	
	public void setProduct(String product) {
		this.product = product;
	}
	
	public String getAmount() {
		return amount;
	}
	
	public void setAmount(String amount) {
		this.amount = amount;
	}
	
	public Order(int id, int customer_id, String product, String amount) {
		super();
		this.id = id;
		this.customer_id = customer_id;
		this.product = product;
		this.amount = amount;
	}
	
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}
}
