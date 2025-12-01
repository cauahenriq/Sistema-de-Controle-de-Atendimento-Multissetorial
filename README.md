# Sistema de Controle de Atendimento Multissetorial (Protótipo)

Protótipo em Java que demonstra gerenciamento de usuários em setores com políticas diferentes:

- Central de Suporte: atendimento por ordem de chegada (FIFO).
- Laboratório de Projetos: atendimento LIFO (pilha).
- Secretaria Acadêmica: atendimento por prioridade numérica (menor = maior prioridade).

Estrutura mínima de diretórios Java:

```
src/main/java/br/university/atendimento/
```

Compilar e executar:

```bash
javac -d out src/main/java/br/university/atendimento/*.java
java -cp out br.university.atendimento.Main
`
