package sorveteria.facade;

public class Estoque {
    public boolean temIngredientes(String sabor) {
        return !sabor.equalsIgnoreCase("Pistache");
    }
}