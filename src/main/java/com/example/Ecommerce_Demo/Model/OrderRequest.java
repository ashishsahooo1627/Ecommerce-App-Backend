package com.example.Ecommerce_Demo.Model;

import java.util.Map;

public class OrderRequest {

    private Map<Long,Integer> productQuantities;

    private Double totalPrice;

    private OrderRequest(){

    }

    public OrderRequest(Map<Long, Integer> productQuantities, Double totalPrice) {
        this.productQuantities = productQuantities;
        this.totalPrice = totalPrice;
    }

    public Map<Long, Integer> getProductQuantities() {
        return productQuantities;
    }

    public void setProductQuantities(Map<Long, Integer> productQuantities) {
        this.productQuantities = productQuantities;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
