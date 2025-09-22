package com.kce.market.exception;

public class InsufficientStockException extends Exception{
    public InsufficientStockException(String message)
    {
    	super(message);
    }
}
