package by.homework.dao;

import by.homework.api.dao.IMessageDao;
import by.homework.dto.Message;
import by.homework.exceptions.DaoException;
import by.homework.util.DataSourceSingleton;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDao implements IMessageDao {

    private Connection getConnection() throws SQLException {
        return DataSourceSingleton.getInstance().getConnection();
    }

    @Override
    public void saveMessage(Message message) throws DaoException {
        final String sql = """
            INSERT INTO messages (sender_id, receiver_id, text, sent_at)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, message.getSenderId());
            stmt.setInt(2, message.getReceiverId());
            stmt.setString(3, message.getText());
            stmt.setTimestamp(4, new Timestamp(message.getSentAt().getTime()));

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DaoException("Не удалось сохранить сообщение", e);
        }
    }

    @Override
    public List<Message> findByReceiverId(int receiverId) throws DaoException {
        final String sql = """
            SELECT m.id, m.sender_id, m.receiver_id, m.text, m.sent_at, u.full_name AS sender_name
            FROM messages m
            JOIN users u ON m.sender_id = u.id
            WHERE m.receiver_id = ?
            ORDER BY m.sent_at DESC
        """;
        return findMessagesByUserId(sql, receiverId);
    }

    @Override
    public List<Message> findBySenderId(int senderId) throws DaoException {
        final String sql = """
            SELECT id, sender_id, receiver_id, text, sent_at
            FROM messages
            WHERE sender_id = ?
            ORDER BY sent_at DESC
        """;
        return findMessagesByUserId(sql, senderId);
    }

    private List<Message> findMessagesByUserId(String sql, int userId) throws DaoException {
        List<Message> messages = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                messages.add(mapResultSetToMessage(rs));
            }

        } catch (SQLException e) {
            throw new DaoException("Ошибка при получении сообщений пользователя с ID: " + userId, e);
        }

        return messages;
    }

    @Override
    public int countMessages() throws DaoException {
        final String sql = "SELECT COUNT(*) FROM messages";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            return rs.next() ? rs.getInt(1) : 0;

        } catch (SQLException e) {
            throw new DaoException("Ошибка при подсчёте количества сообщений", e);
        }
    }

    private Message mapResultSetToMessage(ResultSet rs) throws SQLException {
        return new Message.Builder()
                .id(rs.getInt("id"))
                .senderId(rs.getInt("sender_id"))
                .receiverId(rs.getInt("receiver_id"))
                .text(rs.getString("text"))
                .sentAt(rs.getTimestamp("sent_at"))
                .senderName(safeGet(rs, "sender_name"))
                .build();
    }

    private String safeGet(ResultSet rs, String column) {
        try {
            return rs.findColumn(column) > 0 ? rs.getString(column) : null;
        } catch (SQLException e) {
            return null;
        }
    }
}