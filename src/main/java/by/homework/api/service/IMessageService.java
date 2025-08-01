package by.homework.api.service;

import by.homework.dto.Message;
import by.homework.exceptions.ServiceException;

import java.util.List;

public interface IMessageService {
    void sendMessage(int senderId, int receiverId, String text) throws ServiceException;

    List<Message> getMessagesForUser(int userId) throws ServiceException;

    int getMessageCount() throws ServiceException;
}
