package com.tap.dao;

import java.util.List;
import com.tap.model.OrderItem;

public interface OderItemDAO {

    boolean addOrderItem(OrderItem orderItem);

    List<OrderItem> getOrderItemsByOrderId(int orderId);
}
