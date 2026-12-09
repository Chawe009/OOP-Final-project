package app.model;

public class InvalidWeightException extends IllegalArgumentException {

    public InvalidWeightException(String message) {
        super(message);
    }
}