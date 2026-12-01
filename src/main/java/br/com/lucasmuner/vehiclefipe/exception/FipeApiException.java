package br.com.lucasmuner.vehiclefipe.exception;

public class FipeApiException extends RuntimeException {
    private final int statusCode;

    public FipeApiException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

    public int getStatusCode() { return statusCode; }
}