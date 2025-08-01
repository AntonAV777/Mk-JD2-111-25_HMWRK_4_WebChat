package by.homework.dao;

import by.homework.api.dao.IUserDao;
import by.homework.dto.User;
import by.homework.dto.UserRole;
import by.homework.exceptions.DaoException;
import by.homework.util.DataSourceSingleton;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDao implements IUserDao {

    private final DataSource dataSource = DataSourceSingleton.getInstance().getDataSource();

    private Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    @Override
    public void save(User user) throws DaoException {
        final String sql = """
            INSERT INTO users (login, password, full_name, date_of_birth, registration_date, role)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getLogin());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getFullName());
            stmt.setDate(4, Date.valueOf(user.getDateOfBirth()));
            stmt.setTimestamp(5, Timestamp.valueOf(user.getRegistrationDate()));
            stmt.setString(6, user.getRole().name());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DaoException("Не удалось сохранить пользователя: " + user.getLogin(), e);
        }
    }

    @Override
    public Optional<User> findByLogin(String login) throws DaoException {
        return findUser("SELECT * FROM users WHERE login = ?", login);
    }

    @Override
    public Optional<User> findById(int id) throws DaoException {
        return findUser("SELECT * FROM users WHERE id = ?", id);
    }

    private Optional<User> findUser(String sql, Object param) throws DaoException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (param instanceof String s) {
                stmt.setString(1, s);
            } else if (param instanceof Integer i) {
                stmt.setInt(1, i);
            }

            ResultSet rs = stmt.executeQuery();
            return rs.next() ? Optional.of(mapResultSetToUser(rs)) : Optional.empty();

        } catch (SQLException e) {
            throw new DaoException("Ошибка при поиске пользователя по параметру: " + param, e);
        }
    }

    @Override
    public List<User> findAll() throws DaoException {
        final String sql = "SELECT * FROM users";
        List<User> users = new ArrayList<>();

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }

        } catch (SQLException e) {
            throw new DaoException("Ошибка при получении списка всех пользователей", e);
        }

        return users;
    }

    @Override
    public int count() throws DaoException {
        final String sql = "SELECT COUNT(*) FROM users";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            return rs.next() ? rs.getInt(1) : 0;

        } catch (SQLException e) {
            throw new DaoException("Ошибка при подсчёте пользователей", e);
        }
    }

    @Override
    public boolean existsByLogin(String login) throws DaoException {
        final String sql = "SELECT COUNT(*) FROM users WHERE login = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);
            ResultSet rs = stmt.executeQuery();

            return rs.next() && rs.getInt(1) > 0;

        } catch (SQLException e) {
            throw new DaoException("Ошибка при проверке существования пользователя с логином: " + login, e);
        }
    }

    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        return new User.Builder()
                .id(rs.getInt("id"))
                .login(rs.getString("login"))
                .password(rs.getString("password"))
                .fullName(rs.getString("full_name"))
                .dateOfBirth(rs.getDate("date_of_birth").toLocalDate())
                .registrationDate(rs.getTimestamp("registration_date").toLocalDateTime())
                .role(UserRole.fromString(rs.getString("role")))
                .build();
    }
}