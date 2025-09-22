package com.kce.market.main;
import com.kce.market.model.*;
import com.kce.market.service.*;
import com.kce.market.exception.*;
import java.util.*;
import java.time.LocalDate;
public class Main {
	static Scanner sc=new Scanner(System.in);
    static InventoryService inventory=new InventoryService();
    static OrderManagementService orderService=new OrderManagementService();
	public static void main(String[] args) {
		while(true)
		{
			System.out.println("\n--- Farmer's Market Menu ---");
			System.out.println("1. Add Vendor");
			System.out.println("2. Add Product");
			System.out.println("\3. Place Order");
			System.out.println("4. Record Payment");
			System.out.println("5. Schedule Delivery");
			System.out.println("6. Request Return");
			System.out.println("7. Display Inventory");
			System.out.println("8. Display Orders");
			System.out.println("9. Exit");
			int choice =sc.nextInt();
			sc.nextLine();
			try {
				switch(choice)
				{
				case 1: addVendor();break;
				case 2: addProduct();break;
				case 3: placeOrder();break;
				case 4: recordPayment();break;
				case 5: scheduleDelivery();break;
				case 6: requestReturn();break;
				case 7: inventory.displayInventory();break;
				case 8: orderService.displayOrders();break;
				case 9: System.out.println("Existing program.Thank you!");
				        System.exit(0);
				        break;
				}
			}catch(Exception e)
			{
				System.out.println("Error:"+e.getMessage());
			}
		}
	}
	private static void addVendor()
	{
		System.out.println("Vendor ID:");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.print("Vendor Name:");
		String name=sc.nextLine();
		Vendor v=new Vendor(id,name);
		inventory.addVendor(v);
		System.out.println("Vendor added successfully:"+v);
	}
	private static void addProduct() {
		System.out.println("Product ID:"); 
		int pid =sc.nextInt(); 
		sc.nextLine();
        System.out.println("Product Name:"); 
        String name =sc.nextLine();
        System.out.println("Price:"); 
        double price =sc.nextDouble();
        System.out.println("Stock:"); 
        int stock =sc.nextInt(); 
        sc.nextLine();
        System.out.println("Vendor ID:"); 
        int vid =sc.nextInt(); 
        sc.nextLine();
        Vendor v = inventory.getVendorById(vid);
        if(v != null) 
        {
        	Product p=new Product(pid,name,price,stock,v);
            inventory.addProduct(p);
            System.out.println("Product added successfully:" +p.getName()+"-Rs"+p.getPrice()+"(stock:"+p.getStock()+") for Vendor:" +v.getName());
        }
        else 
        	System.out.println("Vendor not found.");
	}
	private static void placeOrder()throws InsufficientStockException{
		try
		{
			Order o = orderService.createOrder();
        while(true) 
        {
            System.out.println("Product ID to add (0 to finish):"); 
            int pid =sc.nextInt();
            if(pid==0) 
            	break;
            Product p = inventory.getProductById(pid);
            if(p == null) 
            { 
            	System.out.println("Product not found."); 
            	continue; 
            }
            System.out.print("Quantity:"); 
            int qty =sc.nextInt();
            try {
            	 orderService.addItemToOrder(o,p,qty);
            	 System.out.println("Added "+ qty+" x "+p.getName()+" to order. ");
            	 }catch(InsufficientStockException e)
            {
            		 System.out.println(e);
            }
        }
        System.out.println("Order placed:\n" + o);
	}catch(Exception e)
		{
		    System.out.println("Error while placing order:"+e.getMessage());
		}
	}
		private static void recordPayment() {
	    System.out.println("Order ID to pay"); 
	    int oid =sc.nextInt();
	    System.out.println("Payment Type(1-Cash,2-Card):"); 
	    int pt =sc.nextInt(); 
	    sc.nextLine();
	    System.out.println("Amount:"); 
	    double amt =sc.nextDouble(); 
	    sc.nextLine();
	    Payment p =null;
	    if(pt==1) 
	        p=new CashPayment(oid,amt);
	    else if(pt==2) {
	        System.out.println("Card Number:"); 
	        String card =sc.next();
	        p=new CardPayment(oid,amt,card);
	    }
	    Order o=orderService.getOrderById(oid);  
	    if(o!=null) {
	        if(orderService.processPayment(o,p))
	            System.out.println("Payment successful!");
	        else
	            System.out.println("Payment failed!");
	    }
	    else 
	    {
	        System.out.println("Order not found!");
	    }
	}
	private static void scheduleDelivery() {
	    System.out.println("Order ID to schedule:"); 
	    int oid =sc.nextInt();
	    LocalDate date =LocalDate.now().plusDays(2);
	    Order o =orderService.getOrderById(oid);  
	    if(o!=null) 
	    {
	        orderService.scheduledDelivery(o,date);
	        System.out.println("Delivery scheduled for " + date);
	    } 
	    else 
	    {
	        System.out.println("Order not found!");
	    }
	}
	 private static void requestReturn() {
	        System.out.println("OrderItem ID to return:"); 
	        int iid =sc.nextInt();
	        System.out.println("Quantity to return:"); 
	        int qty =sc.nextInt();
	        orderService.getOrders().stream()
	                .flatMap(o->o.getItems().stream())
	                .filter(it->it.getId()==iid)
	                .findFirst()
	                .ifPresentOrElse(it->orderService.processReturn(it,qty),
	                		()->System.out.println("OrderItem not found!"));
	    }

}
