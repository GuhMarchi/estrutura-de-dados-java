# Estrutura de Dados em Java

Exercícios acadêmicos desenvolvidos durante o segundo semestre de Análise e Desenvolvimento de Sistemas, na disciplina de Estrutura de Dados.

## Exercícios

### Análise de cidades — `analise.AnaliseCidades`
Utiliza vetores com dados fixos de cinco cidades para calcular:
- Maior e menor índice de acidentes por mil veículos.
- Média de veículos nas cinco cidades.
- Média de acidentes nas cidades com menos de 2.000 veículos.

Os números pertencem ao exercício e não representam estatísticas oficiais verificadas. Os índices são exibidos arredondados, sem casas decimais.

### Gerenciador de frutas — `ExComplementar.ExComplementar`
Menu no terminal para adicionar, remover, alterar e listar frutas em um vetor de cinco posições. A remoção retira o primeiro elemento e desloca os demais. A alteração utiliza posições de 0 a 4.

### Exemplo inicial — `Main`
Arquivo de exemplo gerado pelo IntelliJ, mantido como parte do projeto original.

## Requisitos e execução

JDK 25 para compilar todos os arquivos, incluindo o exemplo inicial que utiliza `IO.println` e método principal simplificado. Não há bibliotecas externas.

Na pasta do projeto, execute no terminal do macOS ou Linux:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/Main.java src/analise/AnaliseCidades.java src/ExComplementar/ExComplementar.java
java -cp out analise.AnaliseCidades
java -cp out ExComplementar.ExComplementar
```

Execute cada programa separadamente. No IntelliJ IDEA, configure o JDK 25 e execute o método principal da classe desejada.

## Conceitos praticados

Vetores, índices, laços de repetição, condicionais, switch, entrada de dados com Scanner, cálculos e saída formatada.

## Limitações e próximos estudos

- As frutas ficam apenas em memória e são perdidas ao encerrar.
- O menu espera entradas numéricas; letras podem interromper a execução.
- Não há testes automatizados.
- O cálculo de média de acidentes pressupõe ao menos uma cidade com menos de 2.000 veículos nos dados.

Possíveis melhorias: validar entradas, separar operações em métodos e acrescentar testes. O código original dos exercícios foi preservado.

## Autor

Gustavo da Silva Marchi — estudante de Análise e Desenvolvimento de Sistemas.
