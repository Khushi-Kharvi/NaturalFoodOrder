package com.NaturalFoodOrder.servlet;

import java.io.IOException;
import java.util.List;

import com.NaturalFoodOrder.dao.RestaurantDAO;
import com.NaturalFoodOrder.dao.RestaurantDAOImpl;
import com.NaturalFoodOrder.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/HomeServlet")
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        RestaurantDAO dao = new RestaurantDAOImpl();

        List<Restaurant> restaurantList = dao.getAllRestaurants();

        request.setAttribute("restaurantList", restaurantList);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("home.jsp");

        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}