package com.NaturalFoodOrder.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.NaturalFoodOrder.dbUtil.DBConnection;
import com.NaturalFoodOrder.model.Order;
import com.NaturalFoodOrder.model.OrderItem;

public class OrderDAOImpl implements OrderDAO {

    private static final String INSERT_ORDER =
            "INSERT INTO orders(user_id, restaurant_id, total_amount, status, payment_mode) VALUES (?, ?, ?, ?, ?)";

    private static final String INSERT_ORDER_ITEM =
            "INSERT INTO order_items(order_id, menu_id, quantity, subtotal) VALUES (?, ?, ?, ?)";

    private static final String GET_ORDERS_BY_USER =
            "SELECT * FROM orders WHERE user_id=? ORDER BY order_id DESC";

    @Override
    public int placeOrder(Order order) {

        int orderId = 0;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(INSERT_ORDER, PreparedStatement.RETURN_GENERATED_KEYS);
        ) {

            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setDouble(3, order.getTotalAmount());
            ps.setString(4, order.getStatus());
            ps.setString(5, order.getPaymentMode());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                orderId = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderId;
    }

    @Override
    public void addOrderItem(OrderItem item) {

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(INSERT_ORDER_ITEM);
        ) {

            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getMenuId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getSubtotal());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Order> getOrdersByUser(int userId) {

        List<Order> list = new ArrayList<>();

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(GET_ORDERS_BY_USER);
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setRestaurantId(rs.getInt("restaurant_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setOrderDate(rs.getTimestamp("order_date"));

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}