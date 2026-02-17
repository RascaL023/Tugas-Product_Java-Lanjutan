package com.waras.sales_service.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(String msg){ super(msg); }
}
