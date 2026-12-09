# Sistema de Gerenciamento de Restaurantes

Aplicação web para gerenciar o atendimento em restaurantes, bares e outros estabelecimentos de alimentação. O sistema foi pensado para ser **genérico e reutilizável**, podendo ser adaptado a diferentes estabelecimentos.

> 🚧 **Status: em desenvolvimento.** A modelagem do domínio está em andamento. As interfaces e a persistência ainda não foram implementadas.

## Visão geral

O sistema terá duas interfaces com papéis distintos:

- **Interface do garçom:** registra os pedidos de cada mesa e acompanha o atendimento.
- **Interface da cozinha:** exibe os pedidos recebidos para que sejam preparados.

Além do fluxo de pedidos, o sistema controla o fechamento do atendimento e o pagamento pelo caixa.

## Funcionalidades

### Implementado (domínio)

- Modelagem do **atendimento** (`Service`), com solicitação e fechamento controlados por estado
- Aplicação de **desconto** com validação
- **Pagamento** (`Payment`) com os métodos: dinheiro, cartão de débito, cartão de crédito e Pix
- **Caixa** (`Cashier`) como responsável por receber e registrar o pagamento
- Regras de negócio validadas no próprio domínio (pagamento duplicado, valor insuficiente, fechamento sem solicitação, caixa diferente do responsável)

### Planejado

- Interface web para garçons (lançamento de pedidos por mesa)
- Interface web para a cozinha (visualização dos pedidos)
- Persistência dos dados em PostgreSQL
- Estoque e relatórios

## Tecnologias

| Camada | Tecnologia |
|---|---|
| Linguagem | Java |
| Framework | Spring Boot (Spring Web, Validation, DevTools) |
| Build | Maven |
| Banco de dados | PostgreSQL (planejado) |
| Tipo de aplicação | Web |

## Arquitetura

O desenvolvimento começa pelo **domínio em Java puro**, com as regras de negócio isoladas de framework e de banco de dados. Depois, serão adicionadas a camada de persistência (PostgreSQL) e a camada web com as duas interfaces.

```
src/
└── main/
    └── java/
        └── ...restaurante/
            └── model/      # Classes de domínio (Service, Payment, Cashier...)
```

## Como executar

Pré-requisitos:

- JDK instalado
- Maven (ou o wrapper `mvnw` do projeto)

```bash
git clone https://github.com/brunoalves2506/restaurant-management-system.git
cd restaurant-management-system
./mvnw spring-boot:run
```

No Windows, use `mvnw.cmd spring-boot:run`.

> O projeto ainda não possui interface nem banco de dados configurado. Esta seção será atualizada conforme essas partes forem implementadas.

## Roadmap

- [x] Levantamento de requisitos
- [x] Diagrama de classes
- [ ] Finalizar o domínio (mesa, itens do pedido, atendimento, pagamento)
- [ ] Persistência em PostgreSQL
- [ ] Interface do garçom
- [ ] Interface da cozinha
- [ ] Estoque e relatórios

## Autor

**Bruno Alves Ribeiro de Souza**
Estudante na Braz Cubas
[GitHub](https://github.com/brunoalves2506)
