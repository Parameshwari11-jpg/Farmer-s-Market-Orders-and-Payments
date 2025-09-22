package com.kce.market.model;

public class CardPayment extends Payment{
    private String cardNumber;
    public CardPayment(int paymentId,double amount,String cardNumber)
    {
    	super(paymentId,amount);
    	this.cardNumber=cardNumber;
    }
    @Override
    public boolean processPayment()
    {
    	if(cardNumber != null && cardNumber.length() >= 12)
    	{
    		status="COMPLETED";
    		return true;
    	}
    	status="FAILED";
    	return false;
    }
}
