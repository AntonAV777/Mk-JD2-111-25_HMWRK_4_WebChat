package by.homework.controller.filters;

import by.homework.dto.User;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public abstract class BaseSecurityFilter implements Filter {

    protected User getCurrentUser(HttpSession session) {
        Object attr = (session != null) ? session.getAttribute("currentUser") : null;
        return (attr instanceof User user) ? user : null;
    }

    protected void redirect(HttpServletResponse resp, HttpServletRequest req, String path) throws IOException {
        resp.sendRedirect(req.getContextPath() + path);
    }

    protected boolean isUserLoggedIn(User user) {
        return user != null;
    }

    protected boolean hasRole(User user, String role) {
        return user != null && role.equals(user.getRole().name());
    }

    @Override
    public abstract void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException;
}