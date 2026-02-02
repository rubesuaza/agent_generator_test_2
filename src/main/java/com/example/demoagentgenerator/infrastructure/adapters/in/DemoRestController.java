package com.example.demoagentgenerator.infrastructure.adapters.in;

import com.example.demoagentgenerator.application.ports.in.RunDemoUseCase;
import com.example.demoagentgenerator.domain.model.DemoResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Adaptador de entrada: controlador REST para el Demo de Agente (Input Adapter).
 */
@RestController
@RequestMapping("/api/demo")
public class DemoRestController {

    private final RunDemoUseCase runDemoUseCase;

    public DemoRestController(RunDemoUseCase runDemoUseCase) {
        this.runDemoUseCase = runDemoUseCase;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DemoResult> runDemo(@RequestBody(required = false) Map<String, String> body) {
        String input = body != null && body.containsKey("input") ? body.get("input") : null;
        DemoResult result = runDemoUseCase.run(input);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
}
