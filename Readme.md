1. SRP e OCP — Gerador de Relatórios

    Estrutura de arquivos    
        `GeradorRelatorio.java` — interface
        `GeradorPDF.java` — implementação PDF
        `GeradorExcel.java` — implementação Excel
        `GeradorCSV.java` — implementação CSV (extensão via OCP)
        `EmailService.java` — serviço de e-mail
        `RelatorioFinanceiro.java` — classe principal
        `Main.java`

    Princípios aplicados
        **SRP** — `EmailService` tem uma única responsabilidade: enviar e-mails. Separado da lógica de geração de relatórios.
        **OCP** — Novos formatos como `GeradorCSV` são adicionados sem modificar nenhuma classe existente, apenas implementando a interface `GeradorRelatorio`.

2. LSP — Violação e Solução

    Violção
        `Quadrado extends Retangulo` viola o **Liskov Substitution Principle**: um `Quadrado` não consegue honrar o contrato de `Retangulo`, pois não permite largura e altura independentes. O resultado obtido difere do esperado ao substituir um pelo outro.

    Solução
        Remover a herança e fazer ambos implementarem a interface `Forma`. Cada classe define apenas o que precisa, sem herdar restrições incompatíveis.

        - `Forma.java` — interface
        - `Retangulo.java` — implementa Forma
        - `Quadrado.java` — implementa Forma, sem herdar Retangulo
        - `Main.java`


3. Como o DIP reduz o acoplamento e melhora os testes?
    O DIP (Dependency Inversion Principle) determina que as classes devem depender de abstrações (interfaces) e não de implementações concretas.
    Com isso, o sistema fica menos acoplado, pois é possível trocar implementações sem alterar o código principal. Além disso, os testes se tornam mais simples, já que podemos substituir dependências reais por mocks ou fakes, evitando acesso a banco de dados, APIs ou serviços externos durante a execução dos testes.