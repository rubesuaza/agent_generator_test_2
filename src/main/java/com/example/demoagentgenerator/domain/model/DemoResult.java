package com.example.demoagentgenerator.domain.model;

import com.example.demoagentgenerator.domain.exception.InvalidDemoResultException;

import java.time.Instant;

/**
 * Resultado del flujo Demo de Agente (dominio).
 * Invariantes: id no nulo ni en blanco; message no nulo; createdAt no nulo.
 */
public record DemoResult(String id, String message, Instant createdAt) {

    public DemoResult {
        if (id == null || id.isBlank()) {
            throw new InvalidDemoResultException("id no puede ser nulo ni estar en blanco");
        }
        if (message == null) {
            throw new InvalidDemoResultException("message no puede ser nulo");
        }
        if (createdAt == null) {
            throw new InvalidDemoResultException("createdAt no puede ser nulo");
        }
    }
}
