import java.util.ArrayList;
import java.util.List;

public class Topico {
    private final String nome;
    private final List<Assinante> assinantes = new ArrayList<>();

    public Topico(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void inscrever(Assinante a) {
        if (a == null) return;
        if (!assinantes.contains(a)) assinantes.add(a);
    }

    public void desinscrever(Assinante a) {
        assinantes.remove(a);
    }

    // Publicar = muda o estado e notifica automaticamente
    public void publicar(String tituloNoticia) {
        notificar(tituloNoticia);
    }

    private void notificar(String tituloNoticia) {
        for (Assinante a : assinantes) {
            a.atualizar(nome, tituloNoticia);
        }
    }
}
