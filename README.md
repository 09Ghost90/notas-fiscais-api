# Notas Fiscais API

API REST para gerenciamento de notas fiscais, desenvolvida em Java com Spring Boot como projeto de estudo.

Permite cadastrar clientes e produtos, emitir notas fiscais com vários itens e cancelar notas emitidas. O sistema calcula sozinho o valor de cada item e o total da nota.

## Modelo

| Entidade | Descrição |
|---|---|
| **Cliente** | Código e nome |
| **Produto** | Código, descrição e valor unitário |
| **NotaFiscal** | Número, data de emissão, cliente, total, status e data de cancelamento |
| **ItemNotaFiscal** | Sequência, produto, quantidade, valor unitário e valor total |

Um cliente pode ter várias notas. Cada nota pertence a um único cliente e tem um ou mais itens. Cada item referencia um produto.

## Regras de negócio

- **Total do item** = quantidade × valor unitário do produto
- **Total da nota** = soma dos totais dos itens
- O item guarda o preço do produto **no momento da emissão**. Alterar o preço do produto depois não muda as notas já emitidas.
- O código do cliente e do produto e o número da nota são únicos e não podem ser alterados.
- Um cliente com notas fiscais, ou um produto presente em alguma nota, não pode ser excluído.
- Toda nota é criada com o status `EMITIDA` e pode ser cancelada, passando para `CANCELADA`. O cancelamento registra a data e a hora e não pode ser desfeito.
- Uma nota cancelada não pode ser cancelada novamente e continua aparecendo nas consultas, com o status indicado.
- Os itens são definidos na emissão. Para corrigir uma nota, cancele-a e emita uma nova.

## Endpoints

### Clientes
| Método | Rota | Ação |
|---|---|---|
| GET | `/clientes` | Listar |
| GET | `/clientes/{codigo}` | Buscar pelo código |
| POST | `/clientes` | Cadastrar |
| PATCH | `/clientes/{codigo}` | Atualizar o nome |
| DELETE | `/clientes/{codigo}` | Excluir |

### Produtos
| Método | Rota | Ação |
|---|---|---|
| GET | `/produtos` | Listar |
| GET | `/produtos/{codigo}` | Buscar pelo código |
| POST | `/produtos` | Cadastrar |
| PATCH | `/produtos/{codigo}` | Atualizar a descrição e/ou o valor |
| DELETE | `/produtos/{codigo}` | Excluir |

### Notas fiscais
| Método | Rota | Ação |
|---|---|---|
| GET | `/notas` | Listar |
| GET | `/notas/{numero}` | Buscar pelo número |
| POST | `/notas` | Emitir |
| PATCH | `/notas/{numero}/cancelamento` | Cancelar |

Exemplo de emissão (`POST /notas`):

```json
{
  "numero": 1,
  "dataEmissao": "2026-12-16",
  "codigoCliente": 10,
  "itens": [
    { "codigoProduto": 1001, "quantidade": 3 },
    { "codigoProduto": 1004, "quantidade": 2 }
  ]
}
```

O total da nota, os totais dos itens e a sequência dos itens são calculados pelo sistema e não devem ser enviados.

O cancelamento (`PATCH /notas/{numero}/cancelamento`) não recebe corpo na requisição: o status e a data do cancelamento são definidos pelo sistema.

## Como executar

1. Crie um banco PostgreSQL chamado `notas`.
2. Confira a URL e o usuário do banco em `src/main/resources/application.properties`.
3. Defina a senha do banco na variável de ambiente `DB_PASSWORD`.
4. Rode a aplicação:

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`. As tabelas são criadas automaticamente pelo Hibernate.
