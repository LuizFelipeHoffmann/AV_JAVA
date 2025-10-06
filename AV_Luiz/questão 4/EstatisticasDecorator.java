import java.util.List;

public class EstatisticasDecorator extends RelatorioDecorator {
    public EstatisticasDecorator(Relatorio wrappee) { super(wrappee); }

    @Override
    public void gerar(List<Pedido> pedidos) {
        super.gerar(pedidos);
        double total = 0.0;
        for (Pedido p : pedidos) total += p.getValor();
        int qtd = pedidos.size();
        double media = (qtd > 0) ? total / qtd : 0.0;

        System.out.println("\n--- Estatisticas de Faturamento ---");
        System.out.printf("Quantidade de pedidos: %d%n", qtd);
        System.out.printf("Faturamento total: R$ %.2f%n", total);
        System.out.printf("Ticket medio: R$ %.2f%n", media);
    }
}
