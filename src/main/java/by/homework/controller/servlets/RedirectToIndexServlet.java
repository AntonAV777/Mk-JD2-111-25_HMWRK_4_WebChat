package by.homework.controller.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(urlPatterns = "/")
public class RedirectToIndexServlet extends HttpServlet {

    private static final String INDEX_PATH = "/go/index";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String redirectPath = req.getContextPath() + INDEX_PATH;
        resp.sendRedirect(redirectPath);
    }
}