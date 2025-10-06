public class PropostaModelo extends ModeloDocumento {
    public PropostaModelo(String titulo, String corpo, Estilo estilo) {
        super(titulo, corpo, estilo);
    }

    @Override
    public void render() {
        System.out.println("=== PROPOSTA COMERCIAL ===");
        System.out.println("Titulo: " + titulo);
        System.out.println("Corpo: " + corpo);
        System.out.println("Estilo: " + estilo);
    }
}
