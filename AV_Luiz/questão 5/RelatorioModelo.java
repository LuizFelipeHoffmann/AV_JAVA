public class RelatorioModelo extends ModeloDocumento {
    public RelatorioModelo(String titulo, String corpo, Estilo estilo) {
        super(titulo, corpo, estilo);
    }

    @Override
    public void render() {
        System.out.println("=== RELATORIO ===");
        System.out.println("Titulo: " + titulo);
        System.out.println("Corpo: " + corpo);
        System.out.println("Estilo: " + estilo);
    }
}

