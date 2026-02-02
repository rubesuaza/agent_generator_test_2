package com.example.demoagentgenerator.application.services;

import com.example.demoagentgenerator.application.ports.in.RunDemoUseCase;
import com.example.demoagentgenerator.application.ports.out.DemoRepository;
import com.example.demoagentgenerator.domain.model.DemoResult;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

/**
 * Servicio de aplicación: orquesta el caso de uso RunDemo.
 */
@Service
public class DemoService implements RunDemoUseCase {

    private final DemoRepository demoRepository;

    public DemoService(DemoRepository demoRepository) {
        this.demoRepository = demoRepository;
    }

    @Override
    public DemoResult run(String input) {
        String id = UUID.randomUUID().toString();
        String message = "Demo de Agente: " + (input != null && !input.isBlank() ? input : "ok");
        DemoResult result = new DemoResult(id, message, Instant.now());
        return demoRepository.save(result);
    }
}
