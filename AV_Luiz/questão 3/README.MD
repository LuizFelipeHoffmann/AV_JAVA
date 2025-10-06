# Questao 3 – Observer (Inscricao em topicos de noticias)

Usei o padrao **Observer** porque ele combina com a ideia de leitores se inscreverem
em topicos e receberem notificacoes automaticamente quando sai uma noticia nova.

Como funciona aqui:
- Cada **Topico** (politica, esportes, tecnologia) guarda sua lista de assinantes.
- Cada **Leitor** implementa um metodo `atualizar(...)` para ser avisado.
- Quando o site **publica** uma noticia em um topico, esse topico chama `notificar(...)`
  e todos os leitores inscritos recebem a mensagem. O site nao precisa manter isso
  manualmente; o proprio topico cuida de quem avisar.

Vantagens:
- **Desacopla** quem emite a noticia (Topico) de quem recebe (Leitor).
- **Multiplo para multiplo**: varios leitores em varios topicos sem if/else no codigo central.
- **Facil de expandir**: novos topicos ou novos tipos de assinantes entram sem mexer na logica.

Arquitetura resumida:
- `Assinante` (interface) -> contrato para receber notificacao.
- `Leitor` (concreto) -> reage quando chega uma noticia.
- `Topico` (sujeito) -> gerencia inscricoes e dispara as notificacoes.
