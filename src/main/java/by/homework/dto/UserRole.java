package by.homework.dto;

public enum UserRole {
    ADMIN("Admin"),
    USER("User");

    private final String roleName;

    UserRole(String roleName) {
        this.roleName = roleName;
    }

    public String getRoleName() {
        return roleName;
    }

    public static UserRole fromString(String text) {
        for (UserRole role : values()) {
            if (role.roleName.equalsIgnoreCase(text) || role.name().equalsIgnoreCase(text)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Роль \"" + text + "\" не найдена");
    }
}

