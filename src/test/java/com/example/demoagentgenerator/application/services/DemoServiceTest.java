package com.example.demoagentgenerator.application.services;

import com.example.demoagentgenerator.application.ports.out.DemoRepository;
import com.example.demoagentgenerator.domain.model.DemoResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios del servicio de aplicación DemoService.
 */
@DisplayName("DemoService - Application")
class DemoServiceTest {

    private DemoRepository demoRepository;
    private DemoService demoService;

    @BeforeEach
    void setUp() {
        demoRepository = mock(DemoRepository.class);
        demoService = new DemoService(demoRepository);
    }

    @Nested
    @DisplayName("run(String)")
    class Run {

        @Test
        void withValidInput_returnsSavedResultAndMessageContainsInput() {
            DemoResult saved = new DemoResult("id-1", "Demo de Agente: hello", Instant.now());
            when(demoRepository.save(any(DemoResult.class))).thenReturn(saved);

            DemoResult result = demoService.run("hello");

            assertThat(result).isEqualTo(saved);
            assertThat(result.message()).isEqualTo("Demo de Agente: hello");
            verify(demoRepository).save(any(DemoResult.class));
        }

        @Test
        void withNullInput_usesOkInMessage() {
            when(demoRepository.save(any(DemoResult.class))).thenAnswer(inv -> inv.getArgument(0));

            DemoResult result = demoService.run(null);

            assertThat(result.message()).isEqualTo("Demo de Agente: ok");
            verify(demoRepository).save(any(DemoResult.class));
        }

        @Test
        void withBlankInput_usesOkInMessage() {
            when(demoRepository.save(any(DemoResult.class))).thenAnswer(inv -> inv.getArgument(0));

            DemoResult result = demoService.run("");

            assertThat(result.message()).isEqualTo("Demo de Agente: ok");
            verify(demoRepository).save(any(DemoResult.class));
        }

        @Test
        void withWhitespaceOnlyInput_usesOkInMessage() {
            when(demoRepository.save(any(DemoResult.class))).thenAnswer(inv -> inv.getArgument(0));

            DemoResult result = demoService.run("   ");

            assertThat(result.message()).isEqualTo("Demo de Agente: ok");
            verify(demoRepository).save(any(DemoResult.class));
        }

        @Test
        void returnsWhatRepositorySaveReturns() {
            DemoResult fromRepo = new DemoResult("uuid-from-repo", "Demo de Agente: custom", Instant.now());
            when(demoRepository.save(any(DemoResult.class))).thenReturn(fromRepo);

            DemoResult result = demoService.run("custom");

            assertThat(result).isSameAs(fromRepo);
        }

        @Test
        void savedResultHasNonBlankIdAndCreatedAt() {
            when(demoRepository.save(any(DemoResult.class))).thenAnswer(inv -> inv.getArgument(0));

            DemoResult result = demoService.run("test");

            assertThat(result.id()).isNotBlank();
            assertThat(result.createdAt()).isNotNull();
        }
    }
}
