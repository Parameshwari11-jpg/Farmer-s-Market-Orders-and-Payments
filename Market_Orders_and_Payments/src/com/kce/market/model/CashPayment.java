package com.kce.market.model;

public class CashPayment extends Payment{
    public CashPayment(int paymentId,double amount)
    {
    	super(paymentId,amount);
    }
    @Override
    public boolean processPayment()
    {
    	status="COMPLETED";
    	return true;
    }
}
