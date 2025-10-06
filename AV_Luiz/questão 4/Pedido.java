public class Pedido {
    private final String id;
    private final double valor;

    public Pedido(String id, double valor) {
        this.id = id;
        this.valor = valor;
    }

    public String getId() { return id; }
    public double getValor() { return valor; }
}
