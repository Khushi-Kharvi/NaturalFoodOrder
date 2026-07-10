package com.NaturalFoodOrder.dao;

import java.util.List;

import com.NaturalFoodOrder.model.Order;
import com.NaturalFoodOrder.model.OrderItem;

public interface OrderDAO {

    // Insert a new order and return generated orderId
    int placeOrder(Order order);

    // Insert each ordered item into order_items table
    void addOrderItem(OrderItem orderItem);

    // Get all orders of a particular user
    List<Order> getOrdersByUser(int userId);
}