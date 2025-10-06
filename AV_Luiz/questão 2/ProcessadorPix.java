public class ProcessadorPix implements ProcessadorPagamento {
    @Override
    public boolean processar(double valor) {
        System.out.printf("Processando pagamento por PIX: R$ %.2f%n", valor);
        return true;
    }
}
