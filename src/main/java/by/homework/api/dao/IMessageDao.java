package by.homework.api.dao;

import by.homework.dto.Message;
import by.homework.exceptions.DaoException;

import java.util.List;

public interface IMessageDao {
    void saveMessage(Message message) throws DaoException;

    List<Message> findByReceiverId(int receiverId) throws DaoException;
    List<Message> findBySenderId(int senderId) throws DaoException;

    int countMessages() throws DaoException;
}