package com.kce.market.model;
import java.time.LocalDate;

public class Delivery {
     private int deliveryId;
     private String status;
     private LocalDate scheduledDate;
	public Delivery(int deliveryId) {
		this.deliveryId = deliveryId;
		this.status="PENDING";
	}
	public void schedule(LocalDate date)
	{
		scheduledDate=date;
		status="SCHEDULED";
	}
	public void markDelivered()
	{
		status="DELIVERED";
	}
	public String getStatus()
	{
		return status;
	}
}
