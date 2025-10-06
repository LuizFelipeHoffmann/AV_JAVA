import java.util.List;

public class RelatorioBasico implements Relatorio {
    @Override
    public void gerar(List<Pedido> pedidos) {
        System.out.println("=== Relatorio Basico: Lista de Pedidos ===");
        for (Pedido p : pedidos) {
            System.out.printf("- Pedido %s | Valor: R$ %.2f%n", p.getId(), p.getValor());
        }
    }
}
