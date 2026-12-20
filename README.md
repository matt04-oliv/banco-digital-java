# banco-digital-java

# 🏦 Banco Digital em Java

Sistema bancário de console desenvolvido em **Java** para praticar os pilares da **Programação Orientada a Objetos**. Pelo menu interativo é possível criar contas, depositar, sacar, transferir e consultar extratos, com as regras de negócio protegidas por **exceções próprias**.

> Projeto de estudo, inspirado em um desafio prático de POO com contexto bancário.

---

## ✨ Funcionalidades

- Criar **conta corrente** ou **conta poupança**
- **Depositar**, **sacar** e **transferir** entre contas
- Consultar o **extrato** de uma conta ou listar todas
- **Cheque especial** na conta corrente (limite de R$ 500,00)
- **Rendimento** aplicado a todas as contas poupança de uma vez
- Tratamento de erros com exceções personalizadas: saldo insuficiente, valor inválido, conta inexistente e tipo de conta inválido
- Menu resistente a entradas inválidas (letras no lugar de números, vírgula como separador decimal)

---

## 🧠 Conceitos de POO aplicados

| Conceito | Onde aparece |
|---|---|
| **Encapsulamento** | Atributos privados em `Conta`; o saldo só muda por `depositar()` e `sacar()`, que validam as regras |
| **Abstração** | `Conta` é abstrata e `IConta` define o contrato do que toda conta sabe fazer |
| **Herança** | `ContaCorrente` e `ContaPoupanca` estendem `Conta`; as exceções estendem `BancoException` |
| **Polimorfismo** | `sacar()` usa `getSaldoDisponivel()`, que a conta corrente sobrescreve para incluir o cheque especial; `listarContas()` chama o extrato de cada tipo de conta |
| **Composição** | `Banco` possui uma lista de `Conta`; cada `Conta` possui um `Cliente` |
| **Exceções personalizadas** | `BancoException` e suas filhas separam o erro de domínio da forma de exibi-lo |
| **`static` e `final`** | Número sequencial das contas, agência padrão e limite do cheque especial |

---

## 🗺️ Diagrama de classes

```mermaid
classDiagram
    class IConta {
        <<interface>>
        +sacar(double valor)
        +depositar(double valor)
        +transferir(double valor, IConta destino)
        +imprimirExtrato()
    }
    class Conta {
        <<abstract>>
        -int agencia
        -int numero
        -double saldo
        #getSaldoDisponivel() double
        #imprimirInfosComuns()
    }
    class ContaCorrente {
        -double LIMITE_CHEQUE_ESPECIAL
    }
    class ContaPoupanca {
        +aplicarRendimento(double taxa)
    }
    class Cliente {
        -String nome
    }
    class Banco {
        -String nome
        +adicionarConta(Conta conta)
        +buscarPorNumero(int numero) Conta
        +aplicarRendimentoPoupancas(double taxa)
        +calcularSaldoTotal() double
    }
    class Menu
    class BancoException

    IConta <|.. Conta
    Conta <|-- ContaCorrente
    Conta <|-- ContaPoupanca
    Conta --> Cliente : titular
    Banco o-- Conta : contas
    Menu --> Banco
    BancoException <|-- SaldoInsuficienteException
    BancoException <|-- ValorInvalidoException
    BancoException <|-- ContaNaoEncontradaException
    BancoException <|-- CriarContaException
```

---

## 📁 Estrutura do projeto

```
banco-digital-java/
└── src/
    ├── Main.java
    ├── Menu.java
    ├── Banco.java
    ├── IConta.java
    ├── Conta.java
    ├── ContaCorrente.java
    ├── ContaPoupanca.java
    ├── Cliente.java
    ├── BancoException.java
    ├── SaldoInsuficienteException.java
    ├── ValorInvalidoException.java
    ├── ContaNaoEncontradaException.java
    └── CriarContaException.java
```

---

## ▶️ Como executar

**Requisitos:** Java 17 ou superior.

```bash
# clonar o repositório
git clone https://github.com/matt04-oliv/banco-digital-java
cd banco-digital-java

# compilar e executar (ajuste o caminho se seus arquivos estiverem em outra pasta)
javac -d out src/*.java
java -cp out Main
```


---

## 💻 Exemplo de uso

<!-- AJUSTE: substitua pela saída real do seu programa -->
```
===== BANCO DIGITAL =====
1 - Criar conta
2 - Depositar
3 - Sacar
4 - Transferir
5 - Listar contas
6 - Consultar contas
7 - Aplicar rendimento nas poupanças
0 - Sair
Escolha uma opção: 1
Nome do cliente: Matheus Oliveira
Tipo de conta:
1 - Conta Corrente
2 - Conta Poupança
Escolha o tipo: 1
Conta criada! Número: 1

Escolha uma opção: 2
Número da conta: 1
Valor do depósito: 100
Depósito concluído!

Escolha uma opção: 3
Número da conta: 1
Valor do saque: 400
Saque concluído!

Escolha uma opção: 6
Número da conta: 1
=== EXTRATO CONTA CORRENTE ===
Titular: Maria
Agência: 1
Número: 1
Saldo: R$ -300,00
Limite cheque especial: R$ 500,00
Disponível para saque: R$ 200,00

Escolha uma opção: 3
Número da conta: 1
Valor do saque: 300
ERRO: Saldo insuficiente. Saldo disponível: 200.0, valor solicitado: 300.0
```

---

## 🛣️ Próximos passos

- [x] Contas corrente e poupança com herança
- [x] Menu interativo no console
- [x] Exceções personalizadas
- [x] Cheque especial e rendimento da poupança
- [ ] Cobrança de juros sobre o cheque especial
- [ ] Histórico de transações no extrato
- [ ] Interface visual
- [ ] Testes unitários com JUnit
- [ ] Persistência dos dados
- [ ] API REST com Spring Boot

---

## 👤 Autor

Feito por **Matheus Oliveira** · [GitHub](https://github.com/matt04-oliv) · [LinkedIn](https://www.linkedin.com/in/matheus-oliveira-1a8a23267/)