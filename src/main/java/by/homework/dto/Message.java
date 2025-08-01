package by.homework.dto;

import java.util.Date;

public class Message {

    private final int id;
    private final int senderId;
    private final int receiverId;
    private final String text;
    private final Date sentAt;
    private final String senderName;

    private Message(Builder builder) {
        this.id = builder.id;
        this.senderId = builder.senderId;
        this.receiverId = builder.receiverId;
        this.text = builder.text;
        this.sentAt = builder.sentAt;
        this.senderName = builder.senderName;
    }

    public int getId() {
        return id;
    }

    public int getSenderId() {
        return senderId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public String getText() {
        return text;
    }

    public Date getSentAt() {
        return sentAt;
    }

    public String getSenderName() {
        return senderName;
    }

    @Override
    public String toString() {
        return "Сообщение{" +
                "id=" + id +
                ", отправитель=" + senderId +
                ", получатель=" + receiverId +
                ", текст='" + text + '\'' +
                ", время=" + sentAt +
                ", имя отправителя='" + senderName + '\'' +
                '}';
    }

    public static class Builder {
        private int id;
        private int senderId;
        private int receiverId;
        private String text;
        private Date sentAt;
        private String senderName;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder senderId(int senderId) {
            this.senderId = senderId;
            return this;
        }

        public Builder receiverId(int receiverId) {
            this.receiverId = receiverId;
            return this;
        }

        public Builder text(String text) {
            this.text = text;
            return this;
        }

        public Builder sentAt(Date sentAt) {
            this.sentAt = sentAt;
            return this;
        }

        public Builder senderName(String senderName) {
            this.senderName = senderName;
            return this;
        }

        public Message build() {
            if (text == null || text.trim().isEmpty()) {
                throw new IllegalArgumentException("Текст сообщения не должен быть пустым");
            }
            return new Message(this);
        }
    }
}
