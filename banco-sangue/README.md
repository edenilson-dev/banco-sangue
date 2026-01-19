# Banco de Sangue – Backend

API REST desenvolvida em **Java 21 + Spring Boot** para importação e análise de dados de candidatos à doação de sangue.

## Tecnologias utilizadas

- Java 21
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Spring Security (configuração simples)
- Flyway
- MySQL (ou H2 para testes)
- Jackson

## Objetivo do projeto

Processar um arquivo JSON contendo dados de candidatos e disponibilizar estatísticas consolidadas conforme solicitado no teste técnico, sem uso de inteligência artificial ou algoritmos avançados.

## Funcionalidades

### Importação de dados

- Importação de arquivo JSON via upload.
- Processamento em lote.
- Persistência no banco de dados.
- Campos ausentes no JSON são tratados como `null`.

**Endpoint:**


POST /api/importacao

- Tipo: `multipart/form-data`
- Parâmetro: `file`

Resposta:

Importação realizada com sucesso

---

### Estatísticas disponíveis

**Endpoint:**


GET /api/estatisticas

O retorno é feito através de um `record` Java, garantindo imutabilidade e clareza do contrato da API.

#### Dados retornados:

- Quantidade de candidatos por estado
- IMC médio por faixa etária
- Percentual de obesos por sexo
- Média de idade por tipo sanguíneo
- Quantidade de possíveis doadores por tipo sanguíneo receptor

---

### Regras de compatibilidade sanguínea

As regras seguem o padrão de compatibilidade ABO/Rh:

- AB+ pode receber de todos os tipos
- O- pode doar para todos, mas só recebe de O-
- As demais combinações seguem a tabela oficial de compatibilidade

## Segurança e CORS

- Spring Security configurado apenas para controle básico.
- CORS habilitado para permitir consumo pelo frontend Angular em ambiente local.

## Execução do projeto

```bash
mvn spring-boot:run


A aplicação sobe por padrão em:

http://localhost:8080


Observações finais

O projeto não utiliza inteligência artificial.

O foco é processamento de dados, regras de negócio e clareza de código.

Implementação simples e objetiva, conforme solicitado no teste técnico.