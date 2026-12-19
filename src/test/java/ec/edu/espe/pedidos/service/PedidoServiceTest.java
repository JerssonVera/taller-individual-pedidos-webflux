package ec.edu.espe.pedidos.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PedidoServiceTest {

    private PedidoService service;

    @BeforeEach
    void setUp() {
        service = new PedidoService();
    }

    @Test
    void filtraAprobadosMayorIgual100() {
        // Arrange: servicio con datos en memoria

        // Act
        var resultado = service.aprobados().collectList();

        // Assert
        StepVerifier.create(resultado)
                .assertNext(lista -> {
                    assertEquals(3, lista.size());
                    assertTrue(lista.stream().allMatch(p ->
                            "APROBADO".equals(p.estado()) && p.total() >= 100));
                })
                .verifyComplete();
    }

    @Test
    void excluyePedidoPendiente() {
        // Arrange: el pedido 6 es PENDIENTE con total 300

        // Act
        var resultado = service.aprobados().collectList();

        // Assert
        StepVerifier.create(resultado)
                .assertNext(lista -> assertTrue(
                        lista.stream().noneMatch(p -> p.id() == 6L)))
                .verifyComplete();
    }

    @Test
    void clientesSinDuplicadosYOrdenados() {
        // Arrange
        List<String> esperado = List.of("ANA TORRES", "LUIS MORA");

        // Act
        List<String> resultado = service.clientesAprobados();

        // Assert
        assertEquals(esperado, resultado);
    }

    @Test
    void idInexistenteEmiteMonoVacio() {
        // Arrange
        Long idInexistente = 99L;

        // Act
        var resultado = service.buscarPorId(idInexistente);

        // Assert
        StepVerifier.create(resultado).verifyComplete();
    }
}