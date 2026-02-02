package com.example.demoagentgenerator.infrastructure.adapters.out;

import com.example.demoagentgenerator.application.ports.out.DemoRepository;
import com.example.demoagentgenerator.domain.model.DemoResult;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Adaptador de salida: repositorio en memoria para Demo (Output Adapter).
 * Bean registrado en {@link com.example.demoagentgenerator.infrastructure.config.InfrastructureConfig}.
 */
public class InMemoryDemoRepository implements DemoRepository {

    private final Map<String, DemoResult> store = new ConcurrentHashMap<>();

    @Override
    public DemoResult save(DemoResult result) {
        store.put(result.id(), result);
        return result;
    }

    @Override
    public Optional<DemoResult> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }
}
