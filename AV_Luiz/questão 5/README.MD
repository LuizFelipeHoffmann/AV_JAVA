# Questao 5 – Prototype (Modelos de Documentos)

**Por que usei Prototype?**
Porque a empresa ja tem modelos prontos (curriculo, proposta, relatorio) e precisa
criar **copias rapidas e personalizaveis** para cada cliente. Com Prototype, eu mantenho
um **prototipo base** e, quando preciso, **clono** e **customizo** (cores, fonte, logo),
sem recriar toda a estrutura do zero.

**Como ficou:**
- `ModeloDocumento` e a base com `clone()`; faz deep copy do `Estilo`.
- `CurriculoModelo`, `PropostaModelo`, `RelatorioModelo` sao tipos concretos.
- `Estilo` guarda cor, fonte e logo; e clonado junto (deep copy).
- `RegistroModelos` funciona como um catalogo de prototipos (pego o modelo base e clono).

**O ganho:**
- **Rapidez** para gerar um documento novo a partir de um modelo existente.
- **Reuso real** da estrutura: muda so o que precisa (cor, fonte, logo, titulo, corpo).
- **Menos erros** e **menos repeticao**: a base ja vem pronta.

**Exemplo de uso:**
1. Registra os prototipos base (`curriculo`, `proposta`, `relatorio`).
2. Faz `obterClone("proposta")` e personaliza para o cliente (cor, fonte, logo).
3. Renderiza e pronto – sem recriar layout ou se preocupar com detalhes repetitivos.

Assim garantimos que o sistema gera documentos personalizados de forma **rapida,
consistente e flexivel**, preservando os modelos originais.
