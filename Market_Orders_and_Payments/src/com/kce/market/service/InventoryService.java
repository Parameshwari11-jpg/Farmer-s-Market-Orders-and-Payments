package com.kce.market.service;
import com.kce.market.model.*;
import java.util.*;
public class InventoryService {
    private List<Vendor> vendors=new ArrayList<>();
    private List<Product>products=new ArrayList<>();
    public void addVendor(Vendor v)
    {
    	vendors.add(v);
    }
    public void addProduct(Product p)
    {
    	products.add(p);
    	p.getVendor().addProduct(p);
    }
    public Vendor getVendorById(int id)
    {
    	return vendors.stream().filter(v->v.getVendorId()==id).findFirst().orElse(null);
    }
    public Product getProductById(int id)
    {
    	return products.stream().filter(p->p.getProductId()==id).findFirst().orElse(null);
    }
    public void displayInventory()
    {
    	for(Vendor v:vendors)
    	{
    		System.out.println(v);
    		for(Product p:v.getInventory())
    			System.out.println(" "+p);
    	}
    }
}
