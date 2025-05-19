package org.example.realestateagentfinderandappointmentsystem.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.example.realestateagentfinderandappointmentsystem.fileHandlers.UserDashboardSessionHandler;

import java.io.IOException;
import java.util.HashMap;


@WebServlet(name = "UserDashboard", urlPatterns = "/user-dashboard")
public class UserDashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        reloadSession(request);
        request.getRequestDispatcher("/UserDashboard.jsp").forward(request, response);
    }

    protected void reloadSession(HttpServletRequest request) {
        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");
        String password = (String) session.getAttribute("password");

        HashMap<String, String> user = UserDashboardSessionHandler.userSession(email, password);
        request.setAttribute("user", user);
    }
}

