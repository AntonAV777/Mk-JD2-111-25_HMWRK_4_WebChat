package by.homework.controller.servlets;

import by.homework.api.service.IMessageService;
import by.homework.dto.User;
import by.homework.exceptions.ServiceException;
import by.homework.exceptions.UserNotFoundException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/api/message")
public class MessageServlet extends BaseServlet {

    private IMessageService messageService;

    @Override
    public void init() throws ServletException {
        messageService = (IMessageService) getServletContext().getAttribute("messageService");
        if (messageService == null) {
            throw new ServletException("MessageService не найден в контексте.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User sender = getCurrentUser(session);

        if (sender == null) {
            resp.sendRedirect(req.getContextPath() + "/go/signIn");
            return;
        }

        String recipientIdStr = req.getParameter("recipient");
        String text = req.getParameter("text");

        if (isEmpty(recipientIdStr) || isEmpty(text)) {
            showError(req, resp, "Выберите получателя и введите текст сообщения.", "/WEB-INF/ui/user/message.jsp");
            return;
        }

        try {
            int recipientId = Integer.parseInt(recipientIdStr);
            messageService.sendMessage(sender.getId(), recipientId, text);
            resp.sendRedirect(req.getContextPath() + "/go/user/message?status=sent");

        } catch (NumberFormatException e) {
            showError(req, resp, "Неверный формат ID получателя.", "/WEB-INF/ui/user/message.jsp");

        } catch (UserNotFoundException e) {
            showError(req, resp, "Выбранный получатель не найден.", "/WEB-INF/ui/user/message.jsp");

        } catch (ServiceException e) {
            showError(req, resp, "Ошибка сервера при отправке сообщения. Попробуйте позже.", "/WEB-INF/ui/user/message.jsp");

        } catch (Exception e) {
            showError(req, resp, "Произошла непредвиденная ошибка.", "/WEB-INF/ui/user/message.jsp");
        }
    }
}