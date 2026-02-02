package com.example.demoagentgenerator.domain.exception;

/**
 * Excepción de dominio: estado inválido de DemoResult (invariantes violadas).
 */
public class InvalidDemoResultException extends RuntimeException {

    public InvalidDemoResultException(String message) {
        super(message);
    }
}
