public class SelecionarFabrica {
    public static FabricaProcessador porTipo(TipoPagamento tipo) {
        switch (tipo) {
            case CARTAO: return new FabricaCartao();
            case BOLETO: return new FabricaBoleto();
            case PIX: return new FabricaPix();
            default: throw new IllegalArgumentException("Tipo de pagamento nao suportado");
        }
    }

    public static FabricaProcessador porString(String codigo) {
        if (codigo == null) throw new IllegalArgumentException("Codigo nulo");
        switch (codigo.trim().toLowerCase()) {
            case "cartao": return new FabricaCartao();
            case "boleto": return new FabricaBoleto();
            case "pix": return new FabricaPix();
            default: throw new IllegalArgumentException("Codigo de pagamento invalido: " + codigo);
        }
    }
}
