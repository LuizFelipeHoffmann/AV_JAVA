import java.util.Locale;

public class MainPagamento {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        String metodoEscolhido = (args.length > 0) ? args[0] : "pix";
        double valor = 250.00;

        FabricaProcessador fabrica = SelecionarFabrica.porString(metodoEscolhido);
        boolean sucesso = fabrica.pagar(valor);

        System.out.flush();
        System.out.println("Status do pagamento: " + (sucesso ? "APROVADO" : "FALHOU"));
        System.out.flush();

        FabricaProcessador outra = SelecionarFabrica.porTipo(TipoPagamento.BOLETO);
        outra.pagar(480.50);
        System.out.flush();
    }
}
