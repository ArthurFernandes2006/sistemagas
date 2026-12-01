O estudo de caso trata de um Sistema de Controle de Comércio de Gás (base do Sistemagas) voltado à prática de DDL, DML e DQL no MySQL, com foco na modelagem relacional e na integridade referencial entre três entidades principais.   
Entidades e relacionamentosCliente: armazena dados do comprador (idCliente, nomeCliente, telefone, endereco, bairro).
Botijao: armazena informações do produto e do estoque (idBotijao, tipoBotijao, pesoBotijao, valor Unitario, quantidade Estoque).
Pedido: liga um cliente a um botijão (idPedido, idCliente, idBotijao, dataPedido, statusPedido), utilizando chaves estrangeiras para Cliente e Botijao a fim de manter a integridade referencial.
# Sistemagas — Sistema de Controle de Comércio de Gás

> **Estudo de Caso 96:** Modelagem relacional, manipulação de dados (DDL, DML, DQL) e integração Full-Stack (Spring Boot + MySQL + Thymeleaf + Angular 22).

---

## Visão Geral do Projeto
O estudo de caso trata de um Sistema de Controle de Comércio de Gás *(base do Sistemagas)* voltado à prática de *DDL, DML e DQL no MySQL*, com foco na modelagem relacional e na integridade referencial entre três entidades principais. .

---

## Estrutura do Banco de Dados (3 Tabelas)

### 1. `Cliente`
Armazena os dados cadastrais e de entrega dos compradores.

| Campo | Descrição | Observações |
| :--- | :--- | :--- |
| `idCliente` | Identificador único do cliente | *PK* (`AUTO_INCREMENT`) |
| `nomeCliente` | Nome completo do comprador | Obrigatório (`NOT NULL`) |
| `telefone` | Contato telefônico para entrega | Obrigatório |
| `endereco` | Logradouro e número | Obrigatório |
| `bairro` | Bairro de localização | Usado para filtros de rota |

### 2. `Botijao`
Gerencia o catálogo de produtos, especificações e controle de estoque.

| Campo | Descrição | Observações |
| :--- | :--- | :--- |
| `idBotijao` | Identificador único do produto | *PK* (`AUTO_INCREMENT`) |
| `tipoBotijao` | Modelo/tipo (ex: P13, P20, P45) | Obrigatório |
| `pesoBotijao` | Capacidade em quilos | Numérico/Decimal |
| `valorUnitario` | Preço de venda unitário | Numérico/Decimal |
| `quantidadeEstoque` | Saldo disponível em depósito | Controle de disponibilidade |

### 3. `Pedido`
Registra as transações de venda, vinculando um cliente a um botijão específico.

| Campo | Descrição | Observações |
| :--- | :--- | :--- |
| `idPedido` | Identificador único do pedido | *PK* (`AUTO_INCREMENT`) |
| `idCliente` | Referência ao comprador | *FK* → `Cliente(idCliente)` |
| `idBotijao` | Referência ao produto adquirido | *FK* → `Botijao(idBotijao)` |
| `dataPedido` | Data e hora da solicitação | `DATE` / `DATETIME` |
| `statusPedido` | Situação atual (ex: *Pendente*, *Entregue*) | Controle de fluxo |

---

## Relacionamento entre Entidades

```mermaid
erDiagram
    CLIENTE ||--o{ PEDIDO : realiza}  
    BOTIJAO ||--o{ PEDIDO : compoe}

    CLIENTE {
        int idCliente PK
        string nomeCliente
        string telefone
        string endereco
        string bairro
    }

    BOTIJAO {
        int idBotijao PK
        string tipoBotijao
        decimal pesoBotijao
        decimal valorUnitario
        int quantidadeEstoque
    }

    PEDIDO {
        int idPedido PK
        int idCliente FK
        int idBotijao FK
        date dataPedido
        string statusPedido
    }