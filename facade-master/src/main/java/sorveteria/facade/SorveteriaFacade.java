package sorveteria.facade;

public class SorveteriaFacade {

    private Estoque estoque;
    private Cozinha cozinha;
    private Entrega entrega;

    public SorveteriaFacade() {
        this.estoque = new Estoque();
        this.cozinha = new Cozinha();
        this.entrega = new Entrega();
    }

    public String realizarPedido(String sabor, String endereco) {
        if (estoque.temIngredientes(sabor)) {
            String preparo = cozinha.prepararSorvete(sabor);
            String agendamento = entrega.agendarEntrega(endereco);
            return "Pedido confirmado: " + preparo + " e " + agendamento;
        } else {
            return "Pedido cancelado: Ingredientes indisponíveis para " + sabor;
        }
    }
}