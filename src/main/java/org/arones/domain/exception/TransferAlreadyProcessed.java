package org.arones.domain.exception;

public class TransferAlreadyProcessed extends RuntimeException {

    public TransferAlreadyProcessed(String message) {
        super(message);
    }

    public TransferAlreadyProcessed(String message, Throwable cause) {
        super(message, cause);
    }
}
