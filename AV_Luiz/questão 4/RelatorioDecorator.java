import java.util.List;

public abstract class RelatorioDecorator implements Relatorio {
    protected final Relatorio wrappee;

    protected RelatorioDecorator(Relatorio wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void gerar(List<Pedido> pedidos) {
        wrappee.gerar(pedidos);
    }
}
