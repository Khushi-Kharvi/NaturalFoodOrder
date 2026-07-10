package com.NaturalFoodOrder.servlet;

import java.io.IOException;

import com.NaturalFoodOrder.dao.OrderDAO;
import com.NaturalFoodOrder.dao.OrderDAOImpl;
import com.NaturalFoodOrder.model.Cart;
import com.NaturalFoodOrder.model.CartItem;
import com.NaturalFoodOrder.model.Order;
import com.NaturalFoodOrder.model.OrderItem;
import com.NaturalFoodOrder.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("loggedInUser");
        Cart cart = (Cart) session.getAttribute("cart");

        if (user == null || cart == null || cart.isEmpty()) {
            response.sendRedirect("home.jsp");
            return;
        }

        String paymentMode = request.getParameter("paymentMode");

        // Get restaurantId from first cart item
        int restaurantId = cart.getItems().iterator().next().getRestaurantId();

        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setRestaurantId(restaurantId);
        order.setTotalAmount(cart.getTotalPrice());
        order.setStatus("Placed");
        order.setPaymentMode(paymentMode);

        OrderDAO dao = new OrderDAOImpl();

        // Save order and get generated orderId
        int orderId = dao.placeOrder(order);

        // Save each order item
        for (CartItem item : cart.getItems()) {

            OrderItem orderItem = new OrderItem();

            orderItem.setOrderId(orderId);
            orderItem.setMenuId(item.getMenuId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setSubtotal(item.getTotalPrice());

            dao.addOrderItem(orderItem);
        }

        // Clear cart after successful order
        cart.clearCart();
        session.setAttribute("cart", cart);

        response.sendRedirect("orderSuccess.jsp");
    }
}