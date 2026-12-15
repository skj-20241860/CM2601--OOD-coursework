package exceptions;

public class RescueSystemException extends IllegalStateException {

    public RescueSystemException(String msg) {
        super(msg);
    }

    public RescueSystemException(String msg, Throwable cause) {
        super(msg, cause);
    }
}