public abstract class FabricaProcessador {
    public abstract ProcessadorPagamento criarProcessador();

    public boolean pagar(double valor) {
        ProcessadorPagamento p = criarProcessador();
        return p.processar(valor);
    }
}
