package by.homework.controller.servlets;

import by.homework.api.service.IUserService;
import by.homework.exceptions.DuplicateLoginException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@WebServlet("/api/user")
public class UserRegistrationServlet extends BaseServlet {

    private IUserService userService;

    @Override
    public void init() throws ServletException {
        userService = (IUserService) getServletContext().getAttribute("userService");
        if (userService == null) {
            throw new ServletException("UserService not found in servlet context.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String login = req.getParameter("login");
        String password = req.getParameter("password");
        String fullName = req.getParameter("fullName");
        String birthDateParam = req.getParameter("dateOfBirth");

        if (hasEmptyFields(login, password, fullName, birthDateParam)) {
            showError(req, resp, "Все поля обязательны для заполнения.", "/WEB-INF/ui/signUp.jsp");
            return;
        }

        LocalDate dateOfBirth;
        try {
            dateOfBirth = LocalDate.parse(birthDateParam);
        } catch (DateTimeParseException e) {
            showError(req, resp, "Неверный формат даты. Используйте ГГГГ-ММ-ДД.", "/WEB-INF/ui/signUp.jsp");
            return;
        }

        try {
            userService.registerUser(login, password, fullName, dateOfBirth);
            req.setAttribute("message", "Регистрация прошла успешно! Теперь вы можете войти.");
            req.getRequestDispatcher("/WEB-INF/ui/signIn.jsp").forward(req, resp);
        } catch (DuplicateLoginException e) {
            showError(req, resp, e.getMessage(), "/WEB-INF/ui/signUp.jsp");
        } catch (Exception e) {
            showError(req, resp, "Ошибка регистрации. Попробуйте позже.", "/WEB-INF/ui/signUp.jsp");
        }
    }

    private boolean hasEmptyFields(String... fields) {
        for (String field : fields) {
            if (isEmpty(field)) {
                return true;
            }
        }
        return false;
    }
}
