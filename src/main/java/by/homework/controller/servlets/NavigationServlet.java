package by.homework.controller.servlets;

import by.homework.api.service.IMessageService;
import by.homework.api.service.IUserService;
import by.homework.controller.listener.UserSessionListener;
import by.homework.dto.User;
import by.homework.dto.UserRole;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/go/*")
public class NavigationServlet extends HttpServlet {

    private IUserService userService;
    private IMessageService messageService;
    private UserSessionListener tracker;

    @Override
    public void init() throws ServletException {
        userService = (IUserService) getServletContext().getAttribute("userService");
        messageService = (IMessageService) getServletContext().getAttribute("messageService");
        tracker = (UserSessionListener) getServletContext().getAttribute("userTracker");

        if (userService == null || messageService == null || tracker == null) {
            throw new ServletException("Сервисы не инициализированы.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getPathInfo();
        User user = getUser(req);

        if (path == null || "/".equals(path)) {
            redirect(resp, req.getContextPath(), user);
            return;
        }

        if ("sent".equals(req.getParameter("status"))) {
            req.setAttribute("message", "Сообщение успешно отправлено!");
        }

        switch (path) {
            case "/signIn" -> forward(req, resp, "/WEB-INF/ui/signIn.jsp");
            case "/signUp" -> forward(req, resp, "/WEB-INF/ui/signUp.jsp");
            case "/user/message" -> showUserMessage(req, resp, user);
            case "/user/chats" -> showUserChats(req, resp, user);
            case "/admin/statistics" -> showAdminStats(req, resp, user);
            default -> {
                req.setAttribute("error", "Страница не найдена.");
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                forward(req, resp, "/WEB-INF/ui/error.jsp");
            }
        }
    }

    private User getUser(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return (session != null) ? (User) session.getAttribute("currentUser") : null;
    }

    private void redirect(HttpServletResponse resp, String ctx, User user) throws IOException {
        String to = (user == null)
                ? "/go/signIn"
                : (user.getRole() == UserRole.ADMIN)
                ? "/go/admin/statistics"
                : "/go/user/message";

        resp.sendRedirect(ctx + to);
    }

    private void showUserMessage(HttpServletRequest req, HttpServletResponse resp, User user)
            throws ServletException, IOException {

        if (isNotLoggedIn(req, resp, user)) return;

        try {
            req.setAttribute("allUsers", userService.getAllUsers());
        } catch (Exception e) {
            req.setAttribute("error", "Не удалось загрузить список пользователей.");
        }

        forward(req, resp, "/WEB-INF/ui/user/message.jsp");
    }

    private void showUserChats(HttpServletRequest req, HttpServletResponse resp, User user)
            throws ServletException, IOException {

        if (isNotLoggedIn(req, resp, user)) return;

        try {
            req.setAttribute("receivedMessages", messageService.getMessagesForUser(user.getId()));
        } catch (Exception e) {
            req.setAttribute("error", "Не удалось загрузить сообщения.");
        }

        forward(req, resp, "/WEB-INF/ui/user/chats.jsp");
    }

    private void showAdminStats(HttpServletRequest req, HttpServletResponse resp, User user)
            throws ServletException, IOException {

        if (user == null || user.getRole() != UserRole.ADMIN) {
            resp.sendRedirect(req.getContextPath() + "/go/signIn");
            return;
        }

        try {
            req.setAttribute("totalUsers", userService.getUserCount());
            req.setAttribute("totalMessages", messageService.getMessageCount());
            req.setAttribute("activeUsers", tracker.getOnlineUsersInstance());
            forward(req, resp, "/WEB-INF/ui/admin/statistics.jsp");
        } catch (Exception e) {
            req.setAttribute("error", "Ошибка при загрузке статистики: " + e.getMessage());
            forward(req, resp, "/WEB-INF/ui/error.jsp");
        }
    }

    private boolean isNotLoggedIn(HttpServletRequest req, HttpServletResponse resp, User user)
            throws IOException {
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/go/signIn");
            return true;
        }
        return false;
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp, String path)
            throws ServletException, IOException {
        req.getRequestDispatcher(path).forward(req, resp);
    }
}