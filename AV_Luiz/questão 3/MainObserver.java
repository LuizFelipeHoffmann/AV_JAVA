public class MainObserver {
    public static void main(String[] args) {
        Topico politica = new Topico("politica");
        Topico esportes = new Topico("esportes");
        Topico tecnologia = new Topico("tecnologia");

        Leitor luiz = new Leitor("Luiz");
        Leitor ana = new Leitor("Ana");
        Leitor joao = new Leitor("Joao");

        politica.inscrever(luiz);
        politica.inscrever(ana);

        esportes.inscrever(luiz);
        esportes.inscrever(joao);

        tecnologia.inscrever(ana);
        tecnologia.inscrever(joao);

        politica.publicar("Reforma proposta avanca no congresso");
        esportes.publicar("Time X vence o classico por 2 a 1");
        tecnologia.publicar("Novo smartphone anunciado com bateria aprimorada");

        esportes.desinscrever(luiz);
        esportes.publicar("Selecao convoca novos jogadores");
    }
}
