# Projeto: Composição - Pedido de Itens

---
![JAVA](https://camo.githubusercontent.com/011a4e2bb803e4ae1111f9d1bf17e9619952a0d1fc7d0ee625f85fc12ad6ffa5/68747470733a2f2f696d672e736869656c64732e696f2f62616467652f4a6176612d4544384230303f7374796c653d666f722d7468652d6261646765266c6f676f3d6f70656e6a646b266c6f676f436f6c6f723d7768697465)
![IDE](https://img.shields.io/badge/IntelliJ_IDEA-000000.svg?style=for-the-badge&logo=intellij-idea&logoColor=white)

Este projeto faz parte dos exercícios do curso de Java, baseado no material do professor Nelio Alves.  
O objetivo é praticar **composição de objetos**, uso de **listas** e manipulação de **data e hora**.

---

## 📝Descrição do Exercício

O programa lê os dados de um **pedido com N itens** (N informado pelo usuário) e gera um **sumário completo do pedido**.

As informações envolvem:
- Dados do cliente (nome, e-mail, data de nascimento).
- Dados do pedido (momento do pedido, status, lista de itens).
- Dados de cada item (nome do produto, preço unitário, quantidade).

O instante do pedido é registrado automaticamente com o horário do sistema.  
No final, o programa imprime um **resumo detalhado** do pedido, incluindo os subtotais e o valor total.

---

## 🛠️Tecnologias e Conceitos Praticados

- **Composição de classes**
    - `Order` contém um cliente e uma lista de itens (`OrderItem`).
    - `OrderItem` contém um produto (`Product`).
- **Listas (`List`)** para armazenar os itens do pedido dinamicamente.
- **Data e hora** com `LocalDate` e `LocalDateTime`.
- **Enumerações (`enum`)** para representar o status do pedido.
- **Sobrescrita do método `toString`** para gerar relatórios legíveis.

---

## 💻Exemplo de Execução

```text
Enter client data:
Name: Alex Green
Email: alex@gmail.com
Birth date (DD/MM/YYYY): 15/03/1985

Enter order data:
Status: PROCESSING
How many items to this order? 2

Enter #1 item data:
Product name: TV
Product price: 1000.00
Quantity: 1

Enter #2 item data:
Product name: Mouse
Product price: 40.00
Quantity: 2

ORDER SUMMARY:
Order moment: 20/04/2018 11:25:09
Order status: PROCESSING
Client: Alex Green (15/03/1985) - alex@gmail.com
Order items:
TV, $1000.00, Quantity: 1, Subtotal: $1000.00
Mouse, $40.00, Quantity: 2, Subtotal: $80.00
Total price: $1080.00
```

---

## 📂Estrutura do Projeto

- `entities/Client.java` → Representa o cliente.
- `entities/Order.java` → Representa o pedido, com lista de itens.
- `entities/OrderItem.java` → Representa um item dentro do pedido.
- `entities/Product.java` → Representa o produto.
- `entities/enums/OrderStatus.java` → Enum para status do pedido.
- `application/Main.java` → Ponto de entrada do programa.

---

## 🎯Objetivo da Lição

Consolidar o uso de:
- **Composição** como forma de modelagem orientada a objetos.
- **Coleções (`List`)** para manipular grupos de dados.
- **API de datas do Java (`java.time`)** para registrar e formatar datas.
- Boas práticas na construção de objetos e exibição de relatórios.  