package com.example.demoagentgenerator.application.ports.in;

import com.example.demoagentgenerator.domain.model.DemoResult;

/**
 * Puerto de entrada: caso de uso para ejecutar el Demo de Agente.
 */
public interface RunDemoUseCase {

    DemoResult run(String input);
}
