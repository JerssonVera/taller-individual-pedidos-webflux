package ec.edu.espe.pedidos.service;

import ec.edu.espe.pedidos.model.Pedido;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

@Service
public class PedidoService {

    private final List<Pedido> pedidos = List.of(
            new Pedido(1L, "Ana Torres", 150.00, "APROBADO"),
            new Pedido(2L, "Luis Mora", 100.00, "APROBADO"),
            new Pedido(3L, "Ana Torres", 200.00, "APROBADO"),
            new Pedido(4L, "Carla Vega", 80.50, "PENDIENTE"),
            new Pedido(5L, "Luis Mora", 60.00, "PENDIENTE"),
            new Pedido(6L, "Diego Paz", 300.00, "PENDIENTE")
    );

    // Programacion funcional
    private final Predicate<Pedido> aprobadoMayorIgual100 =
            p -> "APROBADO".equals(p.estado()) && p.total() >= 100;

    private final Function<Pedido, String> clienteEnMayusculas =
            p -> p.cliente().toUpperCase();

    private final Consumer<Pedido> resumenConsola = p ->
            System.out.println("Pedido " + p.id() + " | " + p.cliente()
                    + " | " + p.total() + " | " + p.estado());

    private final Supplier<String> mensajeEstado =
            () -> "Servicio activo con " + pedidos.size() + " pedidos en memoria";

    public List<String> clientesAprobados() {
        return pedidos.stream()
                .filter(aprobadoMayorIgual100)
                .map(clienteEnMayusculas)
                .distinct()
                .sorted()
                .toList();
    }

    // Programacion reactiva (se explica en el Paso 3)
    public Flux<Pedido> listar() {
        return Flux.fromIterable(pedidos);
    }

    public Flux<Pedido> aprobados() {
        return Flux.fromIterable(pedidos).filter(aprobadoMayorIgual100);
    }

    public Mono<Pedido> buscarPorId(Long id) {
        return Flux.fromIterable(pedidos)
                .filter(p -> p.id().equals(id))
                .next();
    }

    public Flux<Pedido> eventos() {
        return Flux.fromIterable(pedidos)
                .doOnSubscribe(s -> System.out.println(mensajeEstado.get()))
                .delayElements(Duration.ofSeconds(1))
                .doOnNext(resumenConsola);
    }
}