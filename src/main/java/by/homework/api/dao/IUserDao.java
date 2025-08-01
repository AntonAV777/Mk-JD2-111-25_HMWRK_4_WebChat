package by.homework.api.dao;

import by.homework.dto.User;
import by.homework.exceptions.DaoException;

import java.util.List;
import java.util.Optional;

public interface IUserDao {
    void save(User user) throws DaoException;

    Optional<User> findByLogin(String login) throws DaoException;
    Optional<User> findById(int id) throws DaoException;

    boolean existsByLogin(String login) throws DaoException;

    List<User> findAll() throws DaoException;
    int count() throws DaoException;
}
