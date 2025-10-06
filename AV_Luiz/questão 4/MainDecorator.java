import java.util.*;

public class MainDecorator {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        List<Pedido> pedidos = Arrays.asList(
            new Pedido("A1001", 120.00),
            new Pedido("A1002", 260.50),
            new Pedido("A1003", 80.00),
            new Pedido("A1004", 340.90)
        );

        Relatorio basico = new RelatorioBasico();
        System.out.println("\n[Execucao 1] Relatorio Basico");
        basico.gerar(pedidos);

        Relatorio comStats = new EstatisticasDecorator(basico);
        System.out.println("\n[Execucao 2] Basico + Estatisticas");
        comStats.gerar(pedidos);

        Relatorio comStatsGrafico = new GraficoDecorator(comStats);
        System.out.println("\n[Execucao 3] Basico + Estatisticas + Grafico");
        comStatsGrafico.gerar(pedidos);

        Relatorio comPdf = new PdfDecorator(basico);
        System.out.println("\n[Execucao 4] Basico + PDF");
        comPdf.gerar(pedidos);

        Relatorio completo = new PdfDecorator(new GraficoDecorator(new EstatisticasDecorator(new RelatorioBasico())));
        System.out.println("\n[Execucao 5] Completo (Basico + Estatisticas + Grafico + PDF)");
        completo.gerar(pedidos);
    }
}
