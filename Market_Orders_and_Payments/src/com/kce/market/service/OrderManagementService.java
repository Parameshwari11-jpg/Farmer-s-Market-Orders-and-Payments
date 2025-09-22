package com.kce.market.service;
import com.kce.market.model.*;
import com.kce.market.exception.InsufficientStockException;
import java.time.LocalDate;
import java.util.*;

public class OrderManagementService {
     private List<Order>orders=new ArrayList<>();
     private int orderCounter=1;
     private int orderItemCounter=1;
     private int paymentCounter=1;
     public Order createOrder()
     {
    	 Order o=new Order(orderCounter++);
    	 orders.add(o);
    	 return o;
     }
     public OrderItem addItemToOrder(Order o,Product p,int qty)throws InsufficientStockException
     {
    	 if(qty>p.getStock())throw new InsufficientStockException("Not enought stock");
    	 p.reduceStock(qty);
    	 OrderItem item=new OrderItem(orderItemCounter++,p,qty);
    	 o.addItem(item);
    	 return item;
     }
     public boolean processPayment(Order o,Payment payment)
     {
    	 boolean success=payment.processPayment();
    	 o.setPayment(payment);
    	 return success;
     }
     public void scheduledDelivery(Order o,LocalDate date)
     {
    	 if(!o.getStatus().equals("PAID"))
    	 {
    		 System.out.println("Payment pending.");
    		 return;
    	 }
    	 Delivery d=new Delivery(o.getTotalAmount()>0 ? (int)o.getTotalAmount():1);
    	 d.schedule(date);
    	 o.setDelivery(d);
     }
     public void processReturn(OrderItem item,int qty)
     {
    	 if(qty>item.getQuantity())
    	 {
    		 System.out.println("Return qty exceeds purchased.");
    		 return ;
    	 }
    	 ReturnRequest rr=new ReturnRequest(item.getId(),item,qty);
    	 rr.approve();
    	 System.out.println("Return approved:"+qty+"x"+item.getProduct().getName());
     }
     public void displayOrders()
     {
    	 orders.forEach(System.out::println);
     }
     public Order getOrderById(int orderId) {
    	    return orders.stream()
    	                 .filter(o -> o.getOrderId() == orderId)
    	                 .findFirst()
    	                 .orElse(null);
    	}
     public List<Order> getOrders() {
    	    return orders;
    	}
}
