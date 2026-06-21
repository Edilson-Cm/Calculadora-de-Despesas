# 💰 Domestic Expense Calculator (Gerenciador de Despesas)

Este é um sistema de console robusto para o gerenciamento de finanças e despesas domésticas, desenvolvido em **Java**. O projeto foi estruturado seguindo as melhores práticas da Programação Orientada a Objetos (POO), garantindo a separação de responsabilidades e a escalabilidade do código.

## 🎯 Funcionalidades

- **Adicionar Despesa:** Permite ao usuário cadastrar um gasto informando a descrição, o valor (R$) e a categoria (ex: Moradia, Alimentação, Lazer).
- **Listar Despesas:** Exibe na tela todas as despesas atualmente salvas no sistema de forma formatada.
- **Calcular Total Acumulado:** Percorre todo o histórico de gastos, realiza a soma dos valores e exibe o saldo total gasto pelo usuário.
- **Interface Interativa:** Menu dinâmico em console de fácil navegação que permanece ativo até a escolha expressa de saída pelo usuário.

## 🧠 Conceitos de Engenharia de Software Aplicados

Embora seja um sistema executado via console, a arquitetura foi desenhada simulando o padrão de mercado para aplicações comerciais:

- **Programação Orientada a Objetos (POO):** Divisão clara entre classes de modelagem de dados (`Bean`) e classes responsáveis pelas regras de negócio e manipulação de estados (`Service/Gerenciador`).
- **Encapsulamento:** Proteção dos atributos de dados usando modificadores de acesso `private` e disponibilização controlada via métodos seletores e modificadores (*Getters* e *Setters*).
- **Estruturas de Dados Dinâmicas:** Implementação do `ArrayList` para o gerenciamento de coleções em memória, permitindo o armazenamento flexível sem limite fixo de tamanho.
- **Estruturas de Repetição Modernas:** Uso do laço `for-each` para varredura limpa e performática da lista de objetos durante a exibição e os cálculos matemáticos.
- **Controle de Fluxo Roteirizado:** Implementação da estrutura `switch-case` encapsulada em um laço de repetição `while` ativo para garantir a melhor experiência de usabilidade no menu.

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java (Java SE)
- **IDE Utilizada:** IntelliJ IDEA / Eclipse

## 💻 Como Executar o Projeto

1. Certifique-se de ter o **Java JDK** instalado na sua máquina.
   2. Clone este repositório para o seu ambiente local:
      git clone [https://github.com/Edilson-Cm/Domestic-Expense-Calculator.git](https://github.com/Edilson-Cm/Domestic-Expense-Calculator.git)