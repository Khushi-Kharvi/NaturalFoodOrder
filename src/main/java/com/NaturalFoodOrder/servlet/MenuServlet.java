package com.NaturalFoodOrder.servlet;

import java.io.IOException;
import java.util.List;

import com.NaturalFoodOrder.dao.MenuDAO;
import com.NaturalFoodOrder.dao.MenuDAOImpl;
import com.NaturalFoodOrder.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MenuServlet")
public class MenuServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get restaurant ID from URL
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));

        // Create DAO object
        MenuDAO menuDAO = new MenuDAOImpl();

        // Fetch menu items
        List<Menu> menuList = menuDAO.getMenuByRestaurantId(restaurantId);

        // Send menu list to JSP
        request.setAttribute("menuList", menuList);

        // Forward to menu.jsp
        RequestDispatcher rd = request.getRequestDispatcher("menu.jsp");
        rd.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}