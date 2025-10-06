public abstract class ModeloDocumento implements Cloneable {
    protected String titulo;
    protected String corpo;
    protected Estilo estilo;

    protected ModeloDocumento(String titulo, String corpo, Estilo estilo) {
        this.titulo = titulo;
        this.corpo = corpo;
        this.estilo = estilo;
    }

    @Override
    public ModeloDocumento clone() {
        try {
            ModeloDocumento copia = (ModeloDocumento) super.clone();
            copia.estilo = this.estilo != null ? this.estilo.clone() : null;
            return copia;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setCorpo(String corpo) { this.corpo = corpo; }
    public void setCorPrimaria(String cor) { if (this.estilo != null) this.estilo.setCorPrimaria(cor); }
    public void setFonte(String fonte) { if (this.estilo != null) this.estilo.setFonte(fonte); }
    public void setLogo(String logo) { if (this.estilo != null) this.estilo.setCaminhoLogo(logo); }

    public abstract void render();
}
