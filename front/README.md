
---

# README — FRONTEND  
 **Arquivo:** `frontend/README.md`

```md
# Banco de Sangue – Frontend

Aplicação frontend desenvolvida em **Angular 17 (standalone)** para visualização das estatísticas do banco de sangue.

## Tecnologias utilizadas

- Angular 17
- TypeScript
- Chart.js
- Material Icons
- HTML + CSS responsivo

## Objetivo do projeto

Exibir de forma clara e organizada as estatísticas processadas pelo backend, conforme solicitado no teste técnico, sem uso de inteligência artificial.

## Funcionalidades

### Importação de arquivo JSON

- O usuário pode selecionar um arquivo JSON local.
- O arquivo é enviado para o backend via upload.
- Após a importação, as estatísticas são atualizadas automaticamente.

### Estatísticas exibidas

O dashboard apresenta:

- Quantidade de candidatos por estado
- IMC médio por faixa etária
- Percentual de obesos por sexo
- Média de idade por tipo sanguíneo
- Quantidade de possíveis doadores por tipo sanguíneo receptor

### Gráficos

- Gráfico de barras exibindo a quantidade de possíveis doadores por tipo sanguíneo receptor.
- Implementado com Chart.js.

### Interface

- Layout responsivo (desktop e notebook)
- Cards informativos
- Ícones do Material Icons
- Feedback visual durante carregamento dos dados

## Integração com o backend

O frontend consome os seguintes endpoints:

- `POST /api/importacao`
- `GET /api/estatisticas`

O backend deve estar disponível em:

http://localhost:8080


## Execução do projeto

```bash
npm install
ng serve

A aplicação estará disponível em:

http://localhost:4200


Observações finais

O projeto não utiliza inteligência artificial.

O foco é apresentação clara dos dados e facilidade de uso.

Código simples, direto e adequado para avaliação técnica.