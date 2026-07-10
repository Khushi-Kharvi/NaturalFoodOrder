package com.NaturalFoodOrder.servlet;

import java.io.IOException;

import com.NaturalFoodOrder.dao.MenuDAO;
import com.NaturalFoodOrder.dao.MenuDAOImpl;
import com.NaturalFoodOrder.model.Cart;
import com.NaturalFoodOrder.model.CartItem;
import com.NaturalFoodOrder.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get menuId from form
        int menuId = Integer.parseInt(request.getParameter("menuId"));

        // Get menu details from database
        MenuDAO menuDAO = new MenuDAOImpl();
        Menu menu = menuDAO.getMenuById(menuId);

        if (menu != null) {

            // Get cart from session
            HttpSession session = request.getSession();

            Cart cart = (Cart) session.getAttribute("cart");

            // Create new cart if not present
            if (cart == null) {
                cart = new Cart();
            }

            // Create CartItem
            CartItem item = new CartItem(
                    menu.getMenuId(),
                    menu.getRestaurantId(),
                    menu.getItemName(),
                    menu.getPrice(),
                    1,
                    menu.getImagePath());

            // Add item to cart
            cart.addItem(item);

            // Save cart in session
            session.setAttribute("cart", cart);
        }

        // Redirect to cart page
        response.sendRedirect("cart.jsp");
    }
}