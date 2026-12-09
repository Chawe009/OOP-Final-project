package app.model;

public class InvalidScoreException extends IllegalArgumentException {

    public InvalidScoreException(String message) {
        super(message);
    }
}