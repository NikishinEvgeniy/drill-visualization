package ru.ylab.example.drillvisualization.configuration;

import com.corundumstudio.socketio.Configuration;
import io.socket.client.IO;
import io.socket.client.Socket;
import io.socket.emitter.Emitter;
import lombok.SneakyThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.awaitility.Awaitility.await;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;

@SpringBootTest
class SocketIOServerConfigurationTest {

    @Autowired
    private Configuration socketIOServerConfiguration;

    @Test
    @SneakyThrows
    @DisplayName("(Бизнес) Проверка успешного подключения Socket.io клиента к сконфигурированному серверу")
    public void shouldEstablishConnectionWhenClientInitConnection() {
        // Arrange
        int port = socketIOServerConfiguration.getPort();
        String uri = "http://localhost:%d".formatted(port);
        Socket socket = IO.socket(uri);
        Emitter.Listener connectedListener = spy(Emitter.Listener.class);
        socket.on(Socket.EVENT_CONNECT, connectedListener);

        // Act
        socket.connect();

        // Assert
        await().untilAsserted(
                () -> verify(connectedListener).call()
        );
    }
}