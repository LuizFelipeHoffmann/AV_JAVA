public class Leitor implements Assinante {
    private final String nome;

    public Leitor(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String topico, String tituloNoticia) {
        System.out.printf("Leitor %s recebeu: [%s] %s%n", nome, topico, tituloNoticia);
    }
}
