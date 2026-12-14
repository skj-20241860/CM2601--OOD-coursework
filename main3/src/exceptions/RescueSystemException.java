package exceptions;

public class RescueSystemException extends Exception {

    // Constructor
    public RescueSystemException(String message) {
        super(message);
    }

    // Constructor with original cause
    public RescueSystemException(String message, Throwable cause) {
        super(message, cause);
    }
}