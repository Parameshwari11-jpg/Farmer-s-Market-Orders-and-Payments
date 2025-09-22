package com.kce.market.model;
import java.util.ArrayList;
import java.util.List;
public class Order {
    private int orderId;
    private List<OrderItem> items=new ArrayList<>();
    private double totalAmount;
    private Payment payment;
    private Delivery delivery;
    private String status;
    public Order(int orderId)
    {
    	this.orderId=orderId;
    	this.status="CREATED";
    }
    public void addItem(OrderItem item)
    {
    	items.add(item);
    	calculateTotal();
    }
    public void calculateTotal()
    {
    	totalAmount=items.stream().mapToDouble(OrderItem::getLineTotal).sum();
    }
    public void setPayment(Payment p)
    {
    	payment=p;
    	if("COMPLETED".equals(payment.getStatus()))
    		 status="PAID";
    }
    public void setDelivery(Delivery d)
    {
    	delivery=d;
    	if(status.equals("PAID"))
    		 status="SCHEDULED";
    }
    public List<OrderItem> getItems()
    {
    	return items;
    }
    public String getStatus()
    {
    	return status;
    }
    public double getTotalAmount()
    {
    	return totalAmount;
    }
    public int getOrderId() {
        return orderId;
    }
	@Override
	public String toString() {
		String result="Order #" +orderId + "-Status:" +status +"\n";
		for(OrderItem it:items)
		{
			result += it+"\n";
		}
		result += "Total:Rs" +totalAmount+"\n";
		return result;
	}
}
