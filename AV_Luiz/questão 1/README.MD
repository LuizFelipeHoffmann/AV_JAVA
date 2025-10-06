# Questao 1 – Heranca e Polimorfismo (Sistema de Calculo de Tarifas)

**Por que usei Heranca e Polimorfismo?**  
Porque cada tipo de transporte (terrestre, aereo e maritimo) tem suas **regras proprias de calculo**, mas o sistema precisa tratar todos de forma **generica**, sem repetir codigo ou usar varios `if/else`.

Com a **heranca**, criei uma classe base chamada `Transporte` com o metodo `calcularTarifa()`.  
Cada modalidade (terrestre, aereo, maritimo) **herda** dessa classe e implementa sua propria forma de calcular o valor.

O **polimorfismo** permite que o programa use o mesmo metodo (`calcularTarifa`) para qualquer tipo de transporte, sem precisar saber qual e.  
Assim, o codigo principal fica simples e funciona para todos os tipos de transporte.

**Como ficou:**-
- `Transporte` → classe abstrata que define o metodo `calcularTarifa()`.
- `TransporteTerrestre` → calcula com base na distancia.
- `TransporteAereo` → calcula com base no peso.
- `TransporteMaritimo` → calcula com base no volume e distancia.
- `Main` → instancia os objetos e exibe o resultado de forma generica.

**O ganho:**
- Codigo **organizado e reutilizavel**.  
- Facil de **adicionar novos tipos de transporte** no futuro.  
- Nenhum `if` ou logica duplicada no codigo principal.