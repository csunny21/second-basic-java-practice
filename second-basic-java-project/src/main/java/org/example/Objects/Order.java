package org.example.Objects;

import java.time.LocalDate;

public class Order {

    private long orderId;
    private LocalDate orderDate;
    private String[] product;
    private String customerName;
    private double price;


    public long getOrderId() {
        return orderId;
    }

    public void setOrderId(long orderId) {
        this.orderId = orderId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public String[] getProduct() {
        return product;
    }

    public void setProduct(String[] product) {
        this.product = product;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Order(long orderId, LocalDate orderDate, String[] product, String customerName, double price) {
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.product = product;
        this.customerName = customerName;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", orderDate='" + orderDate + '\'' +
                ", product='" + product + '\'' +
                ", customerName='" + customerName + '\'' +
                ", price=" + price +
                '}';
    }
}
