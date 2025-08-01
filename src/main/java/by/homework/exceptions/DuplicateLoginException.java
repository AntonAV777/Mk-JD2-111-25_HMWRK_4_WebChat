package by.homework.exceptions;

public class DuplicateLoginException extends ServiceException {
    public DuplicateLoginException(String message) {
        super(message);
    }
}