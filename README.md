# 🛍️ EcommerceBS API

Sistema de gerenciamento de pedidos para e-commerce. A API tem como objetivo gerenciar pedidos de clientes em um sistema genérico de vendas, permitindo o cadastro de clientes,
pedidos e avaliações. O sistema possibilita que clientes realizem pedidos e avaliem sua experiência após a conclusão. 

---

## Status do Projeto

> **Em desenvolvimento**

---

## 🛠️ Tecnologias

- Java 21
- Spring Boot
- Spring Web (criação de APIs REST)
- Spring Data JPA (persistência de dados)
- Spring Validation (validação de dados)
- H2 Database (banco de dados em memória)
- Lombok (redução de código)

---

## 🗂️ Entidades Modeladas

### Customer
| Campo  | Tipo    | Validações                                |
|--------|---------|-------------------------------------------| 
| id     | Long    | Gerado automaticamente                    |
| name   | String  | Obrigatório                               |
| email  | String  | Obrigatório, formato de e-mail            |
| cpf    | String  | Obrigatório, padrão 000.000.000-00        |
| phone  | String  | Obrigatório, padrão (00) 00000-0000       |
| active | Boolean | Obrigatório                               |

### Order
| Campo       | Tipo        | Validações                        |
|-------------|-------------|-----------------------------------|
| id          | Long        | Gerado automaticamente            |
| description | String      | Obrigatório                       |
| totalAmount | Double      | Obrigatório, valor positivo       |
| status      | OrderStatus | Obrigatório                       |
| orderDate   | LocalDate   | Obrigatório, data atual ou passada|
| customer    | Customer    | Obrigatório, chave estrangeira    |

### Review
| Campo      | Tipo      | Validações                          |
|------------|-----------|-------------------------------------|
| id         | Long      | Gerado automaticamente              |
| rating     | Integer   | Obrigatório, entre 1 e 5            |
| comment    | String    | Máximo 255 caracteres               |
| reviewDate | LocalDate | Obrigatório, data atual ou passada  |
| order      | Order     | Obrigatório, chave estrangeira      |

---

## 🔗 Endpoints (em atualização)

### Customer (`/customers`)
| Método | Endpoint                          | Descrição                        |
|--------|-----------------------------------|----------------------------------|
| GET    | `/customers`                      | Lista todos os clientes          |
| GET    | `/customers/{id}`                 | Busca cliente por ID             |
| POST   | `/customers`                      | Cadastra novo cliente            |
| PUT    | `/customers/{id}`                 | Atualiza cliente                 |
| DELETE | `/customers/{id}`                 | Remove cliente                   |

### Filtros
| Método | Endpoint                          | Descrição                        |
|--------|-----------------------------------|----------------------------------|
| GET    | `/customers/search?name=moises`   | Busca clientes por nome          |
| GET    | `/customers/status?active=true`   | Filtra clientes por status       |
 
<br/>

### Order (`/orders`)
| Método | Endpoint                              | Descrição                        |
|--------|---------------------------------------|----------------------------------|
| GET    | `/orders`                             | Lista todos os pedidos           |
| GET    | `/orders/{id}`                        | Busca pedido por ID              |
| POST   | `/orders`                             | Cria novo pedido                 |
| PUT    | `/orders/{id}`                        | Atualiza pedido                  |
| DELETE | `/orders/{id}`                        | Remove pedido                    |

### Filtros
| Método | Endpoint                              | Descrição                        |
|--------|---------------------------------------|----------------------------------|
| GET    | `/orders/status?status=DELIVERED`     | Filtra pedidos por status        |
| GET    | `/orders/customer/{customerId}`       | Lista pedidos por cliente        |
| GET    | `/orders/search?description=notebook` | Busca pedidos por descrição      |

<br/>

### Review (`/reviews`)
| Método | Endpoint                        | Descrição                        |
|--------|---------------------------------|----------------------------------|
| GET    | `/reviews`                      | Lista todas as avaliações        |
| GET    | `/reviews/{id}`                 | Busca avaliação por ID           |
| POST   | `/reviews`                      | Cria nova avaliação              |
| PUT    | `/reviews/{id}`                 | Atualiza avaliação               |
| DELETE | `/reviews/{id}`                 | Remove avaliação                 |

### Filtros
| Método | Endpoint                        | Descrição                        |
|--------|---------------------------------|----------------------------------|
| GET    | `/reviews/rating?rating=5`      | Filtra avaliações por nota       |
| GET    | `/reviews/order/{orderId}`      | Busca avaliação por pedido       |

---

## 📄 Paginação e Ordenação

```
GET /customers?page=0&size=5&sort=name,asc
GET /orders?page=0&size=10&sort=orderDate,desc
GET /reviews?page=0&size=10&sort=rating,desc
```

---

## 🔍 Projeção

`GET /orders/summary` retorna uma visão resumida dos pedidos:

```json
{
  "description": "Notebook Dell",
  "totalAmount": 4500.00,
  "status": "Enviado"
}
```

---

## ▶️ Como executar

> Em atualiização.

---

## 👥 Autores

<table>
  <tr>
    <td width="130">
      <img src="https://github.com/moisesBarsoti.png" width="120" style="border-radius: 50%;"/>
    </td>
    <td>
      <b>Moisés Barsoti Andrade de Oliveira</b><br/>
      <b>RM:</b> 565049 &nbsp;&nbsp;|&nbsp;&nbsp;<b>Turma:</b> 2TDSPG - FIAP <br/>
    </td>
  </tr>

  <tr>
    <td width="130">
      <img src="https://github.com/sSofia-s.png" width="120" style="border-radius: 50%;"/>
    </td>
    <td>
      <b>Sofia Siqueira Fontes</b><br/>
      <b>RM:</b> 563829 &nbsp;&nbsp;|&nbsp;&nbsp;<b>Turma:</b> 2TDSPG - FIAP <br/>
    </td>
  </tr>
</table>

---
