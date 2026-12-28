<div align="center">

[![UNIPDS](https://img.shields.io/badge/P%C3%B3s--gradua%C3%A7%C3%A3o-UNIPDS-FF8A3D?style=for-the-badge)](https://github.com/unipds-projetos)
[![Java 25](https://img.shields.io/badge/Java-25-12262B?style=for-the-badge&logo=openjdk&logoColor=white)](https://docs.oracle.com/en/java/javase/25/)
[![Maven](https://img.shields.io/badge/Build-Maven-12262B?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)

</div>

# Zenón Bank: Fraud Detector

Projeto prático da disciplina **Fundamentos Java**, da pós-graduação em **Engenharia de Software com Java + IA da UNIPDS**. Simula o back-end de uma fintech fictícia, o Zenón Bank, que precisa processar milhões de transações para detectar fraudes.

**Status:** em andamento.

**Stack:** Java 25, Maven.

## O que o projeto vai exercitar

- Modelagem de dados com Records
- Collections e Streams
- Leitura de arquivos grandes
- Tratamento de exceções
- Integração com banco de dados
- Concorrência e paralelismo

## Tarefas

Cada tarefa é feita em uma branch própria.

| Tarefa | O que entra | Branch |
|---|---|---|
| 01. Configuração do ambiente e dados | Projeto Maven e dataset PaySim | [`tarefa/01-setup`](https://github.com/marcello222/modulo1-projeto-zenon-bank/tree/tarefa/01-setup) |

## Como executar

Você precisa do JDK 25 e do Maven (o IntelliJ IDEA já traz um).

```shell
git clone https://github.com/marcello222/modulo1-projeto-zenon-bank.git
cd modulo1-projeto-zenon-bank
git switch tarefa/01-setup
cd zenon-fraud-detector
mvn package
java -cp target/classes br.com.zenon.Main
```

## Dataset

O projeto usa o [PaySim](https://www.kaggle.com/datasets/ealaxi/paysim1), um conjunto sintético de transações financeiras (CSV de cerca de 493 MB). Baixe no Kaggle e coloque o CSV em `zenon-fraud-detector/data/`. Essa pasta está no `.gitignore` e não é versionada.

## Créditos

Fork do repositório base da UNIPDS: [unipds-projetos/modulo1-projeto-zenon-bank](https://github.com/unipds-projetos/modulo1-projeto-zenon-bank).

Desenvolvido por [Marcello Eduardo](https://www.linkedin.com/in/marcello-dev-backend-fullstack/).
