package com.kce.market.model;

public abstract class Payment {
    protected int paymentId;
    protected double amount;
    protected String status;
	public Payment(int paymentId, double amount) {
		this.paymentId = paymentId;
		this.amount = amount;
	}
	public int getPaymentId() {
		return paymentId;
	}
	public double getAmount() {
		return amount;
	}
	public String getStatus() {
		return status;
	}
    public abstract boolean processPayment();
}
