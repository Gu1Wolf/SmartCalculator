# SmartCalculator — Nota Final

Aplicativo Android desenvolvido para auxiliar estudantes a calcular a nota necessária na avaliação final (PR) para atingir a média mínima de aprovação.

O projeto foi desenvolvido como parte da minha formação em **Análise e Desenvolvimento de Sistemas**, com foco na aplicação prática de conceitos de desenvolvimento mobile, regras de negócio, validação de dados e armazenamento de informações.

## 📱 Funcionalidades

* Cálculo automático da nota necessária na prova final (PR).
* Entrada das notas **MAP** e **MPAI**.
* Validação dos valores informados pelo usuário.
* Identificação de situações em que o aluno já atingiu a média necessária.
* Mensagens informativas de acordo com a nota necessária.
* Histórico das últimas 3 calculadoras realizadas.
* Botão para limpar os campos sem apagar o histórico.
* Tela "Sobre" com informações do aplicativo e desenvolvedor.
* Interação com teclado e foco dos campos para facilitar o preenchimento.

## 🧮 Regra de cálculo

O aplicativo considera as seguintes ponderações:

| Avaliação        | Peso |
| ---------------- | ---: |
| MAP              |  30% |
| MPAI             |  30% |
| Prova Final (PR) |  40% |

A partir das notas informadas, o aplicativo calcula a nota mínima necessária na prova final para que o estudante alcance a média mínima de aprovação.

Além do cálculo, o sistema trata diferentes cenários, como:

* aluno que já atingiu a média necessária;
* nota necessária dentro do limite permitido;
* nota necessária acima do limite máximo;
* valores inválidos ou fora da faixa aceita.

## 🛠️ Tecnologias

* **Kotlin**
* **Android Studio**
* **Android SDK**
* **Material Design**
* **Git e GitHub**

## 📂 Conceitos aplicados

Durante o desenvolvimento foram aplicados conceitos de:

* Programação orientada a objetos;
* Desenvolvimento de aplicações Android;
* Validação e tratamento de entradas;
* Implementação de regras de negócio;
* Manipulação de eventos de interface;
* Armazenamento de histórico;
* Organização de código;
* Versionamento com Git/GitHub.

## 🚀 Como executar

### Pré-requisitos

* Android Studio instalado;
* Android SDK configurado;
* JDK compatível com a versão do projeto.

### Executando o projeto

1. Clone este repositório:

```bash
git clone https://github.com/Gu1Wolf/SmartCalculator.git
```

2. Abra o projeto no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Execute o aplicativo em um dispositivo Android ou em um emulador.

## 📸 Screenshots

Em breve serão adicionadas capturas de tela da aplicação demonstrando suas principais funcionalidades.

## 👨‍💻 Desenvolvedor

**Guilherme de Souza Ferraz**

Estudante de **Análise e Desenvolvimento de Sistemas**, com interesse em desenvolvimento de software, análise de sistemas, bancos de dados e desenvolvimento de aplicações.

[LinkedIn](https://www.linkedin.com/) • [GitHub](https://github.com/Gu1Wolf)
