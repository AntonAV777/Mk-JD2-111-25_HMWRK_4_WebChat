package by.homework.controller.servlets;

import by.homework.api.service.IUserService;
import by.homework.controller.listener.UserSessionListener;
import by.homework.dto.User;
import by.homework.dto.UserRole;
import by.homework.exceptions.ServiceException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/api/login")
public class LoginServlet extends BaseServlet {

    private IUserService userService;

    @Override
    public void init() throws ServletException {
        Object service = getServletContext().getAttribute("userService");
        if (service instanceof IUserService) {
            userService = (IUserService) service;
        } else {
            throw new ServletException("Сервис пользователей не инициализирован.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String login = req.getParameter("login");
        String password = req.getParameter("password");

        if (isEmpty(login) || isEmpty(password)) {
            showError(req, resp, "Введите логин и пароль.", "/WEB-INF/ui/signIn.jsp");
            return;
        }

        try {
            Optional<User> optionalUser = userService.authenticate(login, password);

            if (optionalUser.isPresent()) {
                loginUser(req, resp, optionalUser.get());
            } else {
                showError(req, resp, "Неверный логин или пароль.", "/WEB-INF/ui/signIn.jsp");
            }

        } catch (ServiceException e) {
            showError(req, resp, "Ошибка сервера. Попробуйте позже.", "/WEB-INF/ui/error.jsp");
        }
    }

    private void loginUser(HttpServletRequest req, HttpServletResponse resp, User user)
            throws IOException {

        HttpSession oldSession = req.getSession(false);
        if (oldSession != null) {
            Optional.ofNullable((User) oldSession.getAttribute("currentUser"))
                    .ifPresent(u -> UserSessionListener.remove(u.getLogin()));
            oldSession.invalidate();
        }

        HttpSession session = req.getSession(true);
        session.setAttribute("currentUser", user);
        UserSessionListener.add(user.getLogin());

        String path = (user.getRole() == UserRole.ADMIN)
                ? "/go/admin/statistics"
                : "/go/user/message";

        resp.sendRedirect(req.getContextPath() + path);
    }
}