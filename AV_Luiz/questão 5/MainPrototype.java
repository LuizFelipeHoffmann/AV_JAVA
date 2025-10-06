public class MainPrototype {
    public static void main(String[] args) {
        Estilo estiloPadrao = new Estilo("#222222", "Arial", "logos/default.png");

        CurriculoModelo curriculoBase = new CurriculoModelo(
                "Curriculo Base",
                "Resumo profissional, experiencia, formacao, habilidades.",
                estiloPadrao);

        PropostaModelo propostaBase = new PropostaModelo(
                "Proposta Base",
                "Escopo do servico, prazos, valores e condicoes comerciais.",
                new Estilo("#0055AA", "Calibri", "logos/empresa.png"));

        RelatorioModelo relatorioBase = new RelatorioModelo(
                "Relatorio Base",
                "Sumario executivo, analises, conclusoes e acoes recomendadas.",
                new Estilo("#333333", "Times", "logos/relatorios.png"));

        RegistroModelos registro = new RegistroModelos();
        registro.registrar("curriculo", curriculoBase);
        registro.registrar("proposta", propostaBase);
        registro.registrar("relatorio", relatorioBase);

        ModeloDocumento curriculoLuiz = registro.obterClone("curriculo");
        curriculoLuiz.setTitulo("Curriculo - Luiz Hoffmann");
        curriculoLuiz.setCorPrimaria("#111111");
        curriculoLuiz.setFonte("Segoe UI");
        curriculoLuiz.setLogo("logos/luiz.png");

        ModeloDocumento propostaAcme = registro.obterClone("proposta");
        propostaAcme.setTitulo("Proposta Comercial - ACME Ltda");
        propostaAcme.setCorPrimaria("#FF5500");
        propostaAcme.setFonte("Roboto");
        propostaAcme.setLogo("logos/acme.png");
        propostaAcme.setCorpo("Escopo sob demanda, entrega em 20 dias, valor R$ 18.500.");

        ModeloDocumento relatorioXpto = registro.obterClone("relatorio");
        relatorioXpto.setTitulo("Relatorio Mensal - XPTO");
        relatorioXpto.setCorPrimaria("#00695C");
        relatorioXpto.setFonte("Montserrat");
        relatorioXpto.setLogo("logos/xpto.png");

        System.out.println("\n--- RENDER PROTOTIPOS BASE ---");
        curriculoBase.render();
        propostaBase.render();
        relatorioBase.render();

        System.out.println("\n--- RENDER COPIAS PERSONALIZADAS ---");
        curriculoLuiz.render();
        propostaAcme.render();
        relatorioXpto.render();

        curriculoLuiz.setCorPrimaria("#000000");
        System.out.println("\nEstilo do curriculo base continua intacto:");
        curriculoBase.render();
    }
}
