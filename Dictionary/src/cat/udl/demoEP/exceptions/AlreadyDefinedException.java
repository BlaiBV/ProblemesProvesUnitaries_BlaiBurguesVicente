package cat.udl.demoEP.exceptions;

public class AlreadyDefinedException extends RuntimeException {
    public AlreadyDefinedException(String message) {
        super(message);
    }
}
