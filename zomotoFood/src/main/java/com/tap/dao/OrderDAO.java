package com.tap.dao;

import com.tap.model.Order;
import java.util.List;

public interface OrderDAO {

    int addOrder(Order order);

    Order getOrderById(int orderId);

    List<Order> getOrdersByUserId(int userId);

    void updateOrderStatus(int orderId, String status);
}
