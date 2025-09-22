package com.kce.market.model;

public class OrderItem {
    private int id;
    private Product product;
    private int quantity;
	public OrderItem(int id, Product product, int quantity) {
		this.id = id;
		this.product = product;
		this.quantity = quantity;
	}
	public int getId() {
		return id;
	}
	public Product getProduct() {
		return product;
	}
	public int getQuantity() {
		return quantity;
	}
	public double getLineTotal()
	{
		return product.getPrice()*quantity;
	}
	@Override
	public String toString() {
		return String.format("%s * %d=Rs %.2f",product.getName(),quantity,getLineTotal());
	}
	
}
