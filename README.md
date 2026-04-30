# 🛍️ EcommerceBS API

Sistema de gerenciamento de pedidos para e-commerce. A API tem como objetivo gerenciar pedidos de clientes em um sistema genérico de vendas, permitindo o cadastro de clientes,
pedidos e avaliações. O sistema possibilita que clientes realizem pedidos e avaliem sua experiência após a conclusão. 

---

## 📑 Sumário

- [🛠️ Tecnologias](#️-tecnologias)  
- [🗂️ Entidades Modeladas](#️-entidades-modeladas)  
  - [Customer](#customer)  
  - [Order](#order)  
  - [Review](#review)  
- [🔗 Endpoints](#-endpoints-em-atualização)  
  - [Customer](#customer-customers)  
    - [Operações CRUD](#customer-customers)  
    - [Filtros](#filtros)  
  - [Order](#order-orders)  
    - [Operações CRUD](#order-orders)  
    - [Filtros](#filtros-1)  
  - [Review](#review-reviews)  
    - [Operações CRUD](#review-reviews)  
    - [Filtros](#filtros-2)  
- [📄 Paginação e Ordenação](#-paginação-e-ordenação)  
- [🔍 Projeção](#-projeção)  
- [🌐 Endpoints - Insomnia](#-endpoints---insomnia)  
- [👥 Autores](#-autores)  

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

## 🌐 Endpoints - Insomnia
Siga os passos abaixo para abrir o arquivo de Teste dos Endpoints no seu aplicativo Insomnia:

### ✅ Passos para execução

1. **Baixe o arquivo do drive pelo link:**
   <a href="https://drive.google.com/file/d/1Y2G4aUXG9kgjkACH9bXIWuoKIdraN_bY/view?usp=drive_link" target="_blank" rel="noopener noreferrer">Clique aqui para baixar o arquivo de teste.</a>  
<br/>

2. **Abra o arquivo no Insomnia.**  
   2.1 - Após baixar o arquivo abra o Insomnia.
   <br/>
   
   2.2 - Clique em **Import**:
   <br/>
   <img src="https://res.cloudinary.com/dt26mfzpw/image/upload/v1774619071/insomnia-print_gaa1p1.png" width="100%" height="800">
   <br/>
   
   2.3 - Adicione o arquivo e depois clique em **Scan**:
   <br/>
   <img src="https://res.cloudinary.com/dt26mfzpw/image/upload/v1774619073/insomnia-print2_nipkyw.png" width="100%" height="800">
   <br/>
   
   2.4 - Verifique se o arquivo está correto e clique em **Import**:
   <br/>
   <img src="https://res.cloudinary.com/dt26mfzpw/image/upload/v1774620799/insomnia-print3_rbuwkc.png" width="100%" height="800">
   <br/>
<br/>

3. **Faça os testes dos Endpoints.**
   <br/>
   <img src="https://res.cloudinary.com/dt26mfzpw/image/upload/v1777551261/endpoints-test_o2qmhu.png" width="100%" height="800"> 
<br/>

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
