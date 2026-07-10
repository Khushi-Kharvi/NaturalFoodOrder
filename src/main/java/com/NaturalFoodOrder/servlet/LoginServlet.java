package com.NaturalFoodOrder.servlet;

import java.io.IOException;

import com.NaturalFoodOrder.dao.UserDAO;
import com.NaturalFoodOrder.dao.UserDAOImpl;
import com.NaturalFoodOrder.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get data from login form
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Create DAO object
        UserDAO userDAO = new UserDAOImpl();

        // Check login
        User user = userDAO.loginUser(email, password);

        if (user != null) {

            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("loggedInUser", user);

            // Redirect to Home Page
            response.sendRedirect("HomeServlet");

        } else {

            // Login failed
            response.sendRedirect("login.jsp?error=Invalid Email or Password");

        }
    }
}