import java.util.List;

public class GraficoDecorator extends RelatorioDecorator {
    public GraficoDecorator(Relatorio wrappee) { super(wrappee); }

    @Override
    public void gerar(List<Pedido> pedidos) {
        super.gerar(pedidos);
        System.out.println("\n--- Grafico (simulado) ---");
        for (Pedido p : pedidos) {
            int barras = (int)Math.round(p.getValor() / 10.0);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < barras; i++) sb.append("|");
            System.out.printf("Pedido %s: %s (R$ %.2f)%n", p.getId(), sb.toString(), p.getValor());
        }
    }
}
