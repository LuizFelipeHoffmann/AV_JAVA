# Questao 4 – Decorator (Relatorios de Vendas)

**Por que usei Decorator?**
Porque o sistema comeca com um relatorio basico e, ao longo do tempo, pode ganhar
funcionalidades opcionais (estatisticas, graficos, PDF). O Decorator permite adicionar
essas camadas **sem mexer** no codigo do relatorio basico: a gente so "embrulha" o
relatorio com novos comportamentos.

**Como ficou:**
- `RelatorioBasico` mostra a lista de pedidos.
- `EstatisticasDecorator` adiciona soma, quantidade e ticket medio.
- `GraficoDecorator` imprime um "grafico" de barras em texto (simulado).
- `PdfDecorator` simula exportacao para PDF.
- `RelatorioDecorator` e a classe base que encapsula (wrap) outro `Relatorio`.

**O ganho:**
- Extensao progressiva, plugavel e combinavel (na ordem que quiser).
- Sem if/else espalhado e sem alterar classes ja prontas.
- Facil de manter e adicionar novas features no futuro.

**Exemplo de uso:**
- So basico: `new RelatorioBasico()`
- Basico + estatisticas: `new EstatisticasDecorator(new RelatorioBasico())`
- Completo: `new PdfDecorator(new GraficoDecorator(new EstatisticasDecorator(new RelatorioBasico())))`

Assim garantimos flexibilidade para crescer o relatorio sem quebrar o que ja funciona.
