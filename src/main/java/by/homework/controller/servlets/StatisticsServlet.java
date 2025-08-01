package by.homework.controller.servlets;

import by.homework.api.service.IMessageService;
import by.homework.api.service.IUserService;
import by.homework.controller.listener.UserSessionListener;
import by.homework.exceptions.ServiceException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/api/admin/statistics")
public class StatisticsServlet extends HttpServlet {

    private IUserService userService;
    private IMessageService messageService;

    @Override
    public void init() throws ServletException {
        Object userAttr = getServletContext().getAttribute("userService");
        Object msgAttr = getServletContext().getAttribute("messageService");

        if (userAttr instanceof IUserService && msgAttr instanceof IMessageService) {
            userService = (IUserService) userAttr;
            messageService = (IMessageService) msgAttr;
        } else {
            throw new ServletException("Сервисы не найдены в ServletContext.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int totalUsers = userService.getUserCount();
            int totalMessages = messageService.getMessageCount();

            List<String> onlineUsers = List.of();
            Object trackerAttr = getServletContext().getAttribute("userTracker");

            if (trackerAttr instanceof UserSessionListener tracker) {
                onlineUsers = tracker.getOnlineUsersInstance();
            }

            req.setAttribute("totalUsers", totalUsers);
            req.setAttribute("totalMessages", totalMessages);
            req.setAttribute("onlineUsers", onlineUsers);

            req.getRequestDispatcher("/WEB-INF/ui/admin/statistics.jsp").forward(req, resp);

        } catch (ServiceException e) {
            req.setAttribute("error", "Ошибка сервера при загрузке статистики.");
            req.getRequestDispatcher("/WEB-INF/ui/error.jsp").forward(req, resp);
        }
    }
}