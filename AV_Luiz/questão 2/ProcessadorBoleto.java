public class ProcessadorBoleto implements ProcessadorPagamento {
    @Override
    public boolean processar(double valor) {
        System.out.printf("Processando pagamento por BOLETO BANCARIO: R$ %.2f%n", valor);
        return true;
    }
}
