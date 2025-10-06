public class CurriculoModelo extends ModeloDocumento {
    public CurriculoModelo(String titulo, String corpo, Estilo estilo) {
        super(titulo, corpo, estilo);
    }

    @Override
    public void render() {
        System.out.println("=== CURRICULO ===");
        System.out.println("Titulo: " + titulo);
        System.out.println("Corpo: " + corpo);
        System.out.println("Estilo: " + estilo);
    }
}
