package ru.ylab.example.drillvisualization.configuration;

import com.corundumstudio.socketio.SocketConfig;
import com.corundumstudio.socketio.SocketIOServer;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class SocketIOServerConfiguration {

    private final SocketIOServerSettings socketIOServerSettings;

    @Bean(initMethod = "start", destroyMethod = "stop")
    public SocketIOServer socketIOServer(com.corundumstudio.socketio.Configuration socketIOConfiguration) {
        return new SocketIOServer(socketIOConfiguration);
    }

    @Bean
    public com.corundumstudio.socketio.Configuration socketIOConfiguration(SocketConfig socketConfig) {
        com.corundumstudio.socketio.Configuration configuration = new com.corundumstudio.socketio.Configuration();
        configuration.setSocketConfig(socketConfig);
        configuration.setPort(socketIOServerSettings.getPort());
        return configuration;
    }

    @Bean
    public SocketConfig socketConfig() {
        SocketConfig socketConfig = new SocketConfig();
        socketConfig.setReuseAddress(true);
        return socketConfig;
    }
}