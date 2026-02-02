package com.example.demoagentgenerator.domain.model;

import com.example.demoagentgenerator.domain.exception.InvalidDemoResultException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Tests unitarios del modelo de dominio DemoResult (invariantes).
 */
@DisplayName("DemoResult - Dominio")
class DemoResultTest {

    private static final String VALID_ID = "id-1";
    private static final String VALID_MESSAGE = "Demo de Agente: ok";
    private static final Instant VALID_CREATED_AT = Instant.parse("2025-01-01T12:00:00Z");

    @Nested
    @DisplayName("Creación válida")
    class ValidCreation {

        @Test
        void creates_with_valid_arguments() {
            DemoResult result = new DemoResult(VALID_ID, VALID_MESSAGE, VALID_CREATED_AT);

            assertThat(result.id()).isEqualTo(VALID_ID);
            assertThat(result.message()).isEqualTo(VALID_MESSAGE);
            assertThat(result.createdAt()).isEqualTo(VALID_CREATED_AT);
        }

        @Test
        void allows_blank_message() {
            DemoResult result = new DemoResult(VALID_ID, "", VALID_CREATED_AT);
            assertThat(result.message()).isEmpty();
        }
    }

    @Nested
    @DisplayName("Invariantes - id")
    class IdInvariants {

        @Test
        void rejects_null_id() {
            assertThatThrownBy(() -> new DemoResult(null, VALID_MESSAGE, VALID_CREATED_AT))
                    .isInstanceOf(InvalidDemoResultException.class)
                    .hasMessageContaining("id");
        }

        @Test
        void rejects_blank_id() {
            assertThatThrownBy(() -> new DemoResult("", VALID_MESSAGE, VALID_CREATED_AT))
                    .isInstanceOf(InvalidDemoResultException.class)
                    .hasMessageContaining("id");
        }

        @Test
        void rejects_whitespace_only_id() {
            assertThatThrownBy(() -> new DemoResult("   ", VALID_MESSAGE, VALID_CREATED_AT))
                    .isInstanceOf(InvalidDemoResultException.class)
                    .hasMessageContaining("id");
        }
    }

    @Nested
    @DisplayName("Invariantes - message")
    class MessageInvariants {

        @Test
        void rejects_null_message() {
            assertThatThrownBy(() -> new DemoResult(VALID_ID, null, VALID_CREATED_AT))
                    .isInstanceOf(InvalidDemoResultException.class)
                    .hasMessageContaining("message");
        }
    }

    @Nested
    @DisplayName("Invariantes - createdAt")
    class CreatedAtInvariants {

        @Test
        void rejects_null_createdAt() {
            assertThatThrownBy(() -> new DemoResult(VALID_ID, VALID_MESSAGE, null))
                    .isInstanceOf(InvalidDemoResultException.class)
                    .hasMessageContaining("createdAt");
        }
    }
}
