import java.util.HashMap;
import java.util.Map;

public class RegistroModelos {
    private final Map<String, ModeloDocumento> mapa = new HashMap<>();

    public void registrar(String chave, ModeloDocumento modelo) {
        mapa.put(chave, modelo);
    }

    public ModeloDocumento obterClone(String chave) {
        ModeloDocumento base = mapa.get(chave);
        if (base == null) throw new IllegalArgumentException("Modelo nao encontrado: " + chave);
        return base.clone();
    }
}
