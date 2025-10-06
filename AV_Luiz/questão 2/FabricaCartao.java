public class FabricaCartao extends FabricaProcessador {
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorCartao();
    }
}
