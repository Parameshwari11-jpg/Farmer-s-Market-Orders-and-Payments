package com.kce.market.model;

public class ReturnRequest {
    private int returnId;
    private OrderItem item;
    private int quantity;
    private String status;
	public ReturnRequest(int returnId, OrderItem item, int quantity) {
		super();
		this.returnId = returnId;
		this.item = item;
		this.quantity = quantity;
		this.status="PENDING";
	}
	public void approve()
	{
		status="APPROVED";item.getProduct().increaseStock(quantity);
	}
	public void reject()
	{
		status="REJECTED";
	}
	public String getStatus()
	{
		return status;
	}
}
