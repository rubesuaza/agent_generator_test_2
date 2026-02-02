package com.example.demoagentgenerator.application.ports.out;

import com.example.demoagentgenerator.domain.model.DemoResult;

import java.util.Optional;

/**
 * Puerto de salida: persistencia/almacenamiento de resultados del demo.
 */
public interface DemoRepository {

    DemoResult save(DemoResult result);

    Optional<DemoResult> findById(String id);
}
