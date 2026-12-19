package ec.edu.espe.pedidos.controller;

import ec.edu.espe.pedidos.model.Pedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest
class PedidoControllerIntegrationTest {

    @Autowired
    private ApplicationContext context;

    private WebTestClient client;

    @BeforeEach
    void setUp() {
        client = WebTestClient.bindToApplicationContext(context).build();
    }

    @Test
    void aprobadosDevuelve200() {
        client.get().uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Pedido.class).hasSize(3);
    }

    @Test
    void pedidoInexistenteDevuelve404() {
        client.get().uri("/api/pedidos/99")
                .exchange()
                .expectStatus().isNotFound();
    }
}