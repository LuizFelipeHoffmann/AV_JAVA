import java.util.List;

public class PdfDecorator extends RelatorioDecorator {
    public PdfDecorator(Relatorio wrappee) { super(wrappee); }

    @Override
    public void gerar(List<Pedido> pedidos) {
        super.gerar(pedidos);
        System.out.println("\n--- Exportando para PDF (simulado) ---");
        System.out.println("Arquivo PDF gerado: relatorio_vendas.pdf (simulado)");
    }
}
