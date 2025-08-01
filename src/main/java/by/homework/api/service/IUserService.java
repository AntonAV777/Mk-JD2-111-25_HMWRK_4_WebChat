package by.homework.api.service;

import by.homework.dto.User;
import by.homework.exceptions.ServiceException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IUserService {
    void registerUser(String login, String password, String fullName, LocalDate dateOfBirth) throws ServiceException;

    Optional<User> authenticate(String login, String password) throws ServiceException;

    User getUserById(int id) throws ServiceException;
    User findUserByLogin(String login) throws ServiceException;

    List<User> getAllUsers() throws ServiceException;

    int getUserCount() throws ServiceException;

    boolean isAdminExist() throws ServiceException;
    void createDefaultAdmin() throws ServiceException;
}
