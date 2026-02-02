package com.example.demoagentgenerator.infrastructure.adapters.out;

import com.example.demoagentgenerator.application.ports.out.DemoRepository;
import com.example.demoagentgenerator.domain.model.DemoResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests de contrato del adaptador de persistencia Demo (Output Adapter).
 */
@DisplayName("InMemoryDemoRepository - Contrato")
class InMemoryDemoRepositoryContractTest {

    private DemoRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryDemoRepository();
    }

    @Test
    void save_returns_saved_result() {
        DemoResult result = new DemoResult("id-1", "message", Instant.now());

        DemoResult saved = repository.save(result);

        assertThat(saved).isEqualTo(result);
    }

    @Test
    void findById_returns_empty_when_not_found() {
        Optional<DemoResult> found = repository.findById("nonexistent");

        assertThat(found).isEmpty();
    }

    @Test
    void findById_returns_result_after_save() {
        DemoResult result = new DemoResult("id-2", "msg", Instant.now());
        repository.save(result);

        Optional<DemoResult> found = repository.findById("id-2");

        assertThat(found).isPresent().get().isEqualTo(result);
    }
}
