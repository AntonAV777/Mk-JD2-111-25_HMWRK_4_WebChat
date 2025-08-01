package by.homework.service;

import by.homework.api.dao.IUserDao;
import by.homework.api.service.IUserService;
import by.homework.dto.User;
import by.homework.dto.UserRole;
import by.homework.exceptions.DaoException;
import by.homework.exceptions.DuplicateLoginException;
import by.homework.exceptions.ServiceException;
import by.homework.exceptions.UserNotFoundException;
import by.homework.util.PasswordHasher;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class UserService implements IUserService {

    private final IUserDao userDao;

    public UserService(IUserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public void registerUser(String login, String password, String fullName, LocalDate dateOfBirth)
            throws ServiceException {
        try {
            if (userDao.existsByLogin(login)) {
                throw new DuplicateLoginException("Пользователь с логином '" + login + "' уже существует.");
            }

            String hashedPassword = PasswordHasher.hashPassword(password);

            User newUser = new User.Builder()
                    .login(login)
                    .password(hashedPassword)
                    .fullName(fullName)
                    .dateOfBirth(dateOfBirth)
                    .registrationDate(LocalDateTime.now())
                    .role(UserRole.USER)
                    .build();

            userDao.save(newUser);

        } catch (DaoException e) {
            throw new ServiceException("Ошибка при регистрации пользователя: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<User> authenticate(String login, String password) throws ServiceException {
        try {
            return userDao.findByLogin(login)
                    .filter(user -> PasswordHasher.checkPassword(password, user.getPassword()));
        } catch (DaoException e) {
            throw new ServiceException("Ошибка при аутентификации: " + e.getMessage(), e);
        }
    }

    @Override
    public User getUserById(int id) throws ServiceException {
        try {
            return getUserOrThrow(id, "Пользователь не найден с ID: " + id);
        } catch (DaoException | UserNotFoundException e) {
            throw new ServiceException("Ошибка при получении пользователя: " + e.getMessage(), e);
        }
    }

    @Override
    public List<User> getAllUsers() throws ServiceException {
        try {
            return userDao.findAll();
        } catch (DaoException e) {
            throw new ServiceException("Ошибка получения списка пользователей: " + e.getMessage(), e);
        }
    }

    @Override
    public int getUserCount() throws ServiceException {
        try {
            return userDao.count();
        } catch (DaoException e) {
            throw new ServiceException("Ошибка подсчёта пользователей: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean isAdminExist() throws ServiceException {
        try {
            return userDao.findByLogin("admin").isPresent();
        } catch (DaoException e) {
            throw new ServiceException("Ошибка проверки администратора: " + e.getMessage(), e);
        }
    }

    @Override
    public void createDefaultAdmin() throws ServiceException {
        try {
            if (!isAdminExist()) {
                String login = "admin";
                String password = "admin";

                User admin = new User.Builder()
                        .login(login)
                        .password(PasswordHasher.hashPassword(password))
                        .fullName("Главный Администратор")
                        .dateOfBirth(LocalDate.of(1990, 1, 1))
                        .registrationDate(LocalDateTime.now())
                        .role(UserRole.ADMIN)
                        .build();

                userDao.save(admin);
                System.out.println("Дефолтный администратор создан.");
            }
        } catch (DaoException e) {
            throw new ServiceException("Ошибка создания администратора: " + e.getMessage(), e);
        }
    }

    @Override
    public User findUserByLogin(String login) throws ServiceException {
        try {
            return userDao.findByLogin(login)
                    .orElseThrow(() -> new UserNotFoundException("Пользователь не найден с логином: " + login));
        } catch (DaoException | UserNotFoundException e) {
            throw new ServiceException("Ошибка поиска пользователя по логину: " + e.getMessage(), e);
        }
    }

    private User getUserOrThrow(int id, String errorMessage) throws DaoException, UserNotFoundException {
        return userDao.findById(id).orElseThrow(() -> new UserNotFoundException(errorMessage));
    }
}