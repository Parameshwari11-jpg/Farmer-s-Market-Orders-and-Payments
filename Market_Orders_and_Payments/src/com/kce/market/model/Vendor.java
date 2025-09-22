package com.kce.market.model;
import java.util.*;

public class Vendor {
    private int vendorId;
    private String name;
    private List<Product> inventory=new ArrayList<>();
    public Vendor(int vendorId,String name)
    {
    	this.vendorId=vendorId;
    	this.name=name;
    }
    public int getVendorId()
    {
    	return vendorId;
    }
    public String getName()
    {
    	return name;
    }
    public List<Product> getInventory()
    {
    	return inventory;
    }
    public void addProduct(Product p)
    {
    	inventory.add(p);
    }
    @Override
    public String toString()
    {
    	return "Vendor["+vendorId+"]" + name;
    }
}
