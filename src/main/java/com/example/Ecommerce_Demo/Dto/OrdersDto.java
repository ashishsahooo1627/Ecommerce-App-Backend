package com.example.Ecommerce_Demo.Dto;
import java.util.Date;
import java.util.List;

public class OrdersDto {

    private Long id;

    private double totalAmount;

    private String status;

    private Date orderDate;

    private String username;

    private String email;

    private List<OrderItemsDto>orderItemsDtos;

    public OrdersDto(){

    }

    public OrdersDto(Long id, double totalAmount, String status, Date orderDate,  List<OrderItemsDto> orderItemsDtos) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
        this.orderItemsDtos = orderItemsDtos;
    }

    public OrdersDto(Long id, double totalAmount, String status, Date orderDate, String username, String email, List<OrderItemsDto> orderItemsDtos) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
        this.username = username;
        this.email = email;
        this.orderItemsDtos = orderItemsDtos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<OrderItemsDto> getOrderItemsDtos() {
        return orderItemsDtos;
    }

    public void setOrderItemsDtos(List<OrderItemsDto> orderItemsDtos) {
        this.orderItemsDtos = orderItemsDtos;
    }
}
