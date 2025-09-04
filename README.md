# Pomodoro Timer - Java CLI

## Descrição

Este é um **Pomodoro Timer** desenvolvido em **Java** para ser utilizado diretamente no **terminal/console**.  
O timer permite que o usuário escolha entre períodos de foco e pausas, funcionando de forma **manual**, ou seja, você decide quando iniciar cada sessão.

O projeto também possui um **alerta sonoro** que toca ao final do timer, usando um arquivo `.wav`.

---

## Funcionalidades

- Escolher entre:
  - **Foco (25 minutos)**
  - **Pausa curta (5 minutos)**
  - **Pausa longa (15 minutos)**
- Aviso sonoro ao final do período usando `SoundPlayer`.
- Interface de terminal simples e interativa.
- Encerramento do programa quando desejado.

---

## Estrutura do Projeto

PomodoroTimer/
├─ src/
│ ├─ Alarm.wav
│ ├─ Pomodoro.java
│ └─ SoundPlayer.java
└─ README.md

- `Pomodoro.java`: Classe principal com a lógica do timer e menu de opções.
- `SoundPlayer.java`: Classe auxiliar responsável por tocar o arquivo `.wav` ao final do timer.
- `Alarm.wav`: Som que toca ao final de cada período.

---

## Como Compilar e Rodar

### 1. Compilar

Abra o terminal na pasta `src`:

```bash
javac Pomodoro.java SoundPlayer.java
```

### 2. Rodar

```bash
java Pomodoro
```

