package by.homework.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class User {

    private final int id;
    private final String login;
    private final String password;
    private final String fullName;
    private final LocalDate dateOfBirth;
    private final LocalDateTime registrationDate;
    private final UserRole role;

    private User(Builder builder) {
        this.id = builder.id;
        this.login = builder.login;
        this.password = builder.password;
        this.fullName = builder.fullName;
        this.dateOfBirth = builder.dateOfBirth;
        this.registrationDate = builder.registrationDate;
        this.role = builder.role;
    }

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public UserRole getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "Пользователь{" +
                "id=" + id +
                ", логин='" + login + '\'' +
                ", имя='" + fullName + '\'' +
                ", роль=" + role +
                '}';
    }

    public static class Builder {

        private int id;
        private String login;
        private String password;
        private String fullName;
        private LocalDate dateOfBirth;
        private LocalDateTime registrationDate;
        private UserRole role = UserRole.USER; // значение по умолчанию

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder login(String login) {
            this.login = login;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public Builder dateOfBirth(LocalDate dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
            return this;
        }

        public Builder registrationDate(LocalDateTime registrationDate) {
            this.registrationDate = registrationDate;
            return this;
        }

        public Builder role(UserRole role) {
            this.role = role;
            return this;
        }

        public User build() {
            if (login == null || login.isBlank()) {
                throw new IllegalArgumentException("Логин не может быть пустым");
            }
            if (password == null || password.isBlank()) {
                throw new IllegalArgumentException("Пароль не может быть пустым");
            }
            if (fullName == null || fullName.isBlank()) {
                throw new IllegalArgumentException("Полное имя не может быть пустым");
            }
            if (role == null) {
                throw new IllegalArgumentException("Роль пользователя не задана");
            }
            if (registrationDate == null) {
                registrationDate = LocalDateTime.now();
            }
            return new User(this);
        }
    }
}