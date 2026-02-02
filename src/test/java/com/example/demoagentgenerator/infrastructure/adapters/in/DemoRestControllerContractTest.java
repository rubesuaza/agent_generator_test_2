package com.example.demoagentgenerator.infrastructure.adapters.in;

import com.example.demoagentgenerator.application.ports.in.RunDemoUseCase;
import com.example.demoagentgenerator.domain.model.DemoResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests de contrato del adaptador REST (Input Adapter).
 */
@WebMvcTest(DemoRestController.class)
@DisplayName("DemoRestController - Contrato")
class DemoRestControllerContractTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockBean
    RunDemoUseCase runDemoUseCase;

    @Test
    void post_demo_returns_201_and_result_body() throws Exception {
        DemoResult result = new DemoResult("id-1", "Demo de Agente: hello", Instant.now());
        when(runDemoUseCase.run(any())).thenReturn(result);

        mockMvc.perform(post("/api/demo")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("input", "hello"))))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value("id-1"))
                .andExpect(jsonPath("$.message").value("Demo de Agente: hello"))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void post_demo_without_body_accepts_and_returns_result() throws Exception {
        DemoResult result = new DemoResult("id-2", "Demo de Agente: ok", Instant.now());
        when(runDemoUseCase.run(any())).thenReturn(result);

        mockMvc.perform(post("/api/demo")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Demo de Agente: ok"));
    }
}
