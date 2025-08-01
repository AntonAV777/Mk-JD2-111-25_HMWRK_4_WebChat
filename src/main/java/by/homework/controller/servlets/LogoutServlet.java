package by.homework.controller.servlets;

import by.homework.controller.listener.UserSessionListener;
import by.homework.dto.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/api/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);
        if (session != null) {
            User user = (User) session.getAttribute("currentUser");
            if (user != null) {
                UserSessionListener.remove(user.getLogin());
            }
            session.invalidate();
        }

        resp.sendRedirect(req.getContextPath() + "/go/signIn");
    }
}