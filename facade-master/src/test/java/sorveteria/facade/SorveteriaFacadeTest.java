package sorveteria.facade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SorveteriaFacadeTest {

    @Test
    void deveRealizarPedidoComSucesso() {
        SorveteriaFacade fachada = new SorveteriaFacade();

        String resultado = fachada.realizarPedido("Chocolate", "Rua das Flores, 123");

        assertEquals("Pedido confirmado: Sorvete de Chocolate preparado e Entrega agendada para: Rua das Flores, 123", resultado);
    }

    @Test
    void deveCancelarPedidoPorFaltaDeEstoque() {
        SorveteriaFacade fachada = new SorveteriaFacade();

        String resultado = fachada.realizarPedido("Pistache", "Rua das Flores, 123");

        assertEquals("Pedido cancelado: Ingredientes indisponíveis para Pistache", resultado);
    }
}