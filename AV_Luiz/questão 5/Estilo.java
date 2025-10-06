public class Estilo implements Cloneable {
    private String corPrimaria;
    private String fonte;
    private String caminhoLogo;

    public Estilo(String corPrimaria, String fonte, String caminhoLogo) {
        this.corPrimaria = corPrimaria;
        this.fonte = fonte;
        this.caminhoLogo = caminhoLogo;
    }

    public String getCorPrimaria() { return corPrimaria; }
    public String getFonte() { return fonte; }
    public String getCaminhoLogo() { return caminhoLogo; }

    public void setCorPrimaria(String corPrimaria) { this.corPrimaria = corPrimaria; }
    public void setFonte(String fonte) { this.fonte = fonte; }
    public void setCaminhoLogo(String caminhoLogo) { this.caminhoLogo = caminhoLogo; }

    @Override
    public Estilo clone() {
        try {
            return (Estilo) super.clone(); 
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return "Estilo{cor='" + corPrimaria + "', fonte='" + fonte + "', logo='" + caminhoLogo + "'}";
    }
}
