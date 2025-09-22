package com.kce.market.model;

public class Product {
    private int productId;
    private String name;
    private double price;
    private int stock;
    private Vendor vendor;
    public Product(int productId,String name,double price,int stock,Vendor vendor)
    {
    	this.productId=productId;
    	this.name=name;
    	this.price=price;
    	this.stock=stock;
    	this.vendor=vendor;
    }
    public int getProductId()
    {
    	return productId;
    }
    public String getName()
    {
    	return name;
    }
    public double getPrice()
    {
    	return price;
    }
    public int getStock()
    {
    	return stock;
    }
    public Vendor getVendor()
    {
    	return vendor;
    }
    public void reduceStock(int qty)
    {
    	if(qty<=stock)
    		stock -= qty;
    	else throw new IllegalArgumentException("Not enought stock");
    }
    public void increaseStock(int qty)
    {
    	stock += qty;
    }
    @Override
    public String toString()
    {
    	return String.format("[%d] %s -Rs %.2f(stock:%d)",productId,name,price,stock);
    }
}
