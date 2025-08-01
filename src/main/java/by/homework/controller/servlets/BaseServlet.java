package by.homework.controller.servlets;

import by.homework.dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public abstract class BaseServlet extends HttpServlet {

    protected User getCurrentUser(HttpSession session) {
        Object attr = (session != null) ? session.getAttribute("currentUser") : null;
        return (attr instanceof User user) ? user : null;
    }

    protected void showError(HttpServletRequest req, HttpServletResponse resp, String message, String path)
            throws ServletException, IOException {
        req.setAttribute("error", message);
        req.getRequestDispatcher(path).forward(req, resp);
    }

    protected boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
