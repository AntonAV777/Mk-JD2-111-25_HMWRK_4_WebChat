package by.homework.service;

import by.homework.api.dao.IMessageDao;
import by.homework.api.dao.IUserDao;
import by.homework.api.service.IMessageService;
import by.homework.dto.Message;
import by.homework.dto.User;
import by.homework.exceptions.DaoException;
import by.homework.exceptions.ServiceException;
import by.homework.exceptions.UserNotFoundException;

import java.time.Instant;
import java.util.Date;
import java.util.List;

public class MessageService implements IMessageService {

    private final IMessageDao messageDao;
    private final IUserDao userDao;

    public MessageService(IMessageDao messageDao, IUserDao userDao) {
        this.messageDao = messageDao;
        this.userDao = userDao;
    }

    @Override
    public void sendMessage(int senderId, int receiverId, String text) throws ServiceException {
        try {
            User sender = getUserOrThrow(senderId, "Отправитель не найден с ID: " + senderId);
            User receiver = getUserOrThrow(receiverId, "Получатель не найден с ID: " + receiverId);

            Message message = new Message.Builder()
                    .senderId(sender.getId())
                    .receiverId(receiver.getId())
                    .text(text)
                    .sentAt(Date.from(Instant.now()))
                    .build();

            messageDao.saveMessage(message);

        } catch (DaoException | UserNotFoundException e) {
            throw new ServiceException("Ошибка отправки сообщения: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Message> getMessagesForUser(int userId) throws ServiceException {
        try {
            return messageDao.findByReceiverId(userId);
        } catch (DaoException e) {
            throw new ServiceException("Ошибка получения сообщений пользователя: " + e.getMessage(), e);
        }
    }

    @Override
    public int getMessageCount() throws ServiceException {
        try {
            return messageDao.countMessages();
        } catch (DaoException e) {
            throw new ServiceException("Ошибка подсчёта сообщений: " + e.getMessage(), e);
        }
    }

    private User getUserOrThrow(int id, String errorMessage) throws DaoException, UserNotFoundException {
        return userDao.findById(id).orElseThrow(() -> new UserNotFoundException(errorMessage));
    }
}