package com.olidata.minerva.common.exception;

public class MinervaException extends RuntimeException {
    
    public MinervaException(String message) {
        super(message);
    }

    public MinervaException(String message, Throwable cause) {
        super(message, cause);
    }
}
