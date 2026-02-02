package com.example.demoagentgenerator.infrastructure.config;

import com.example.demoagentgenerator.application.ports.out.DemoRepository;
import com.example.demoagentgenerator.infrastructure.adapters.out.InMemoryDemoRepository;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de la capa de infraestructura: wiring de adaptadores de salida.
 * Permite sustituir InMemoryDemoRepository por otra implementación (ej. JPA) vía perfil o bean.
 */
@Configuration
public class InfrastructureConfig {

    @Bean
    @ConditionalOnMissingBean(DemoRepository.class)
    public DemoRepository demoRepository() {
        return new InMemoryDemoRepository();
    }
}
