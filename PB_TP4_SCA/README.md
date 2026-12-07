# Projeto de Bloco - TP4
## Sistema de Controle Acadêmico (SCA)

Implementação dos exercícios 4 e 5 do TP4 em Java, com arquitetura em camadas e injeção de dependências por construtor.

### Tecnologias
- Java 17 ou superior
- IntelliJ IDEA
- Maven, sem bibliotecas externas

### Camadas
- `models`: entidades Aluno e Turma.
- `repository`: operações sobre listas em memória.
- `service`: regras de negócio e validações.
- `ui`: chamadas de interface pelo console e tratamento de exceções.
- `Main`: instancia as dependências e executa os cenários de teste.

### Regras implementadas
- IDs de alunos e turmas maiores que zero e únicos.
- Nomes com mais de dois caracteres.
- Turma começa com `aberta = false`.
- Máximo de cinco alunos por turma.
- Mínimo de dois alunos para abrir uma turma.
- Somente turmas não abertas podem ser excluídas.

### Execução
1. Abra a pasta do projeto no IntelliJ IDEA.
2. Configure o Project SDK para Java 17 ou superior.
3. Aguarde a importação do Maven.
4. Abra `src/main/java/br/com/sca/Main.java`.
5. Execute o método `main`.

Os dados são mantidos em listas durante a execução, conforme solicitado no enunciado. Não há banco de dados.
