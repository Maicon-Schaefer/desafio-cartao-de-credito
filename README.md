# 💳 Simulação de Cartão de Crédito

Desafio final do módulo **Java: trabalhando com listas e coleções de dados**, da trilha Back-End Java da Alura.

## 📋 Sobre o projeto

Programa de console que simula o uso de um cartão de crédito:

- O usuário define o limite do cartão
- Cadastra compras (descrição e valor)
- O programa desconta cada compra do limite
- Compras acima do limite disponível são recusadas
- Ao finalizar, exibe as compras **ordenadas por valor** e o saldo restante

## 🛠️ Conceitos praticados

- `ArrayList` para armazenar as compras
- Interface `Comparable` e método `compareTo`
- `Collections.sort()` para ordenação
- Encapsulamento (atributos privados, getters e setters)
- Sobrescrita do método `toString()`
- Laço `while` e leitura de dados com `Scanner`

## 📁 Estrutura

| Arquivo | Função |
|---|---|
| `Principal.java` | Classe principal, controla o fluxo do programa |
| `Cartao.java` | Guarda o limite e desconta as compras |
| `Compra.java` | Representa uma compra e define a ordenação por valor |

## ▶️ Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/SEU-USUARIO/desafio-cartao-credito.git
   ```
2. Abra o projeto em uma IDE Java (IntelliJ, Eclipse, VS Code)
3. Execute a classe `Principal`

## 💡 Exemplo de uso

```
Digite o limite do cartão
500
Digite a descrição da compra:
Teclado
Digite o valor da compra:
150
Digite 0 para sair ou 1 para continuar
1
Digite a descrição da compra:
Mouse
Digite o valor da compra:
80
Digite 0 para sair ou 1 para continuar
0
***********************
COMPRAS REALIZADAS
[Compra: Mouse - R$80.0, Compra: Teclado - R$150.0]

Saldo do cartão: 270.0
***********************
```

## 👤 Autor

Feito por **Maicon** durante os estudos na Alura.
