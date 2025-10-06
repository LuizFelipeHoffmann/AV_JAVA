public class ProcessadorCartao implements ProcessadorPagamento {
    @Override
    public boolean processar(double valor) {
        System.out.printf("Processando pagamento por CARTAO DE CREDITO: R$ %.2f%n", valor);
        return true;
    }
}
