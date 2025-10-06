# Questao 2 – Factory Method (Sistema de Pagamentos)

Usei o padrao **Factory Method** porque ele ajuda o sistema a criar o tipo certo de
processador de pagamento (cartao, boleto ou pix) sem precisar usar varios `if` e `new`
espalhados pelo codigo principal.

Com o Factory Method, eu deixo a responsabilidade de **criar o objeto certo**
para classes-fabrica especificas (uma fabrica para cada tipo de pagamento).  
Assim, se no futuro a empresa quiser adicionar outro metodo (ex: "ApplePay"),
basta criar uma nova classe sem mexer no resto do codigo.

O resultado e um codigo **mais limpo, organizado e facil de manter**, que
mostra bem o conceito de **desacoplar a criacao do uso**.

Em resumo:
- A criacao dos objetos fica nas fabricas (`FabricaCartao`, `FabricaBoleto`, `FabricaPix`).
- O codigo principal (`MainPagamento`) apenas chama a fabrica, sem saber como o objeto e criado.
- Facil de expandir e modificar, mantendo o mesmo formato.
