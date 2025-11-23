package models;

import java.util.Map;

public class Order {
    private Long orderId;
    private Map<Product, Integer> product;
    private OrderStatus orderStatus;

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Map<Product, Integer> getProduct() {
        return product;
    }

    public void setProduct(Map<Product, Integer> product) {
        this.product = product;
    }
}
