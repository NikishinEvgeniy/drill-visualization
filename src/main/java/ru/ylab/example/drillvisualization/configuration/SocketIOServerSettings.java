package ru.ylab.example.drillvisualization.configuration;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

@Data
@Validated
@Configuration
@ConfigurationProperties("socket.io.server")
public class SocketIOServerSettings {
    @PositiveOrZero
    private Integer port;
}