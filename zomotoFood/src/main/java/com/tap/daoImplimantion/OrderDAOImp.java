package com.tap.daoImplimantion;

import com.tap.model.Order;
import com.tap.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImp {

    private Connection getConnection() throws SQLException {
        return DBConnection.getConnection();
    }

    // INSERT ORDER
   

        // INSERT ORDER
        public int addOrder(Order order) {

            int orderId = 0;

            String sql =
                "INSERT INTO orders " +
                "(userId, restaurantId, orderDate, totalAmount, address, status, paymentMethod) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (
                Connection conn = getConnection();
                PreparedStatement ps = conn.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
                )
            ) {

                ps.setInt(1, order.getUserId());
                ps.setInt(2, order.getRestaurantId());
                ps.setTimestamp(3, order.getOrderDate());
                ps.setDouble(4, order.getTotalAmount());
                ps.setString(5, order.getAddress());
                ps.setString(6, order.getStatus());
                ps.setString(7, order.getPaymentMethod());

                int rows = ps.executeUpdate(); // IMPORTANT

                if (rows > 0) {
                    ResultSet rs = ps.getGeneratedKeys();
                    if (rs.next()) {
                        orderId = rs.getInt(1);
                    }
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return orderId;
        }
    

    // GET ORDER BY ID
    public Order getOrderById(int orderId) {
        Order order = null;

        String sql = "SELECT * FROM orders WHERE orderId = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                order = new Order();
                order.setOrderId(rs.getInt("orderId"));
                order.setUserId(rs.getInt("userId"));
                order.setRestaurantId(rs.getInt("restaurantId"));
                order.setOrderDate(rs.getTimestamp("orderDate"));
                order.setTotalAmount(rs.getDouble("totalAmount"));
                order.setAddress(rs.getString("address"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMethod(rs.getString("paymentMethod"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return order;
    }

    // GET ORDERS BY USER ID
    public List<Order> getOrdersByUserId(int userId) {
        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE userId = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order order = new Order();
                order.setOrderId(rs.getInt("orderId"));
                order.setUserId(rs.getInt("userId"));
                order.setRestaurantId(rs.getInt("restaurantId"));
                order.setOrderDate(rs.getTimestamp("orderDate"));
                order.setTotalAmount(rs.getDouble("totalAmount"));
                order.setAddress(rs.getString("address"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMethod(rs.getString("paymentMethod"));

                orders.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    // UPDATE ORDER STATUS
    public void updateOrderStatus(int orderId, String status) {

        String sql = "UPDATE orders SET status = ? WHERE orderId = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
