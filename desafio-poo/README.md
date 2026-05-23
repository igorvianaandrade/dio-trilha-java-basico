# 📱 iPhone 2007 - Modelagem Orientada a Objetos em Java

Este projeto é uma representação simplificada do iPhone apresentado em 2007, com base no conceito central do dispositivo:

> “Um iPod, um telefone e um comunicador de internet — tudo em um único dispositivo.”

O objetivo é aplicar conceitos de **Programação Orientada a Objetos (POO)** como:
- Interfaces
- Abstração
- Polimorfismo

---

# 🧠 Arquitetura do Projeto - Ver diagrama UML em docs: uml-diagram.png

O sistema foi modelado com base em três funcionalidades principais:

- 🎵 Reprodutor Musical  
- 📞 Aparelho Telefônico  
- 🌐 Navegador de Internet  

Cada funcionalidade foi definida como uma **interface**, permitindo flexibilidade e desacoplamento.

---

# 🔌 Interfaces

## 🎵 ReprodutorMusical
Responsável pelas operações de música:
- tocar()
- pausar()
- selecionarMusica(String musica)

## 📞 AparelhoTelefonico
Responsável pelas operações de telefonia:
- ligar(String numero)
- atender()
- iniciarCorreioVoz()

## 🌐 NavegadorInternet
Responsável pelas operações de navegação:
- exibirPagina(String url)
- adicionarNovaAba()
- atualizarPagina()

---

# ⚙️ Implementações

As interfaces são implementadas por classes específicas:

- `IPodApp` → Reprodutor musical  
- `PhoneApp` → AparelhoTelefonico  
- `InternetApp` → NavegadorInternet

---

# 🍎 Classe Principal: IPhone

A classe `IPhone` implementa todas as interfaces.

- `IPhone` → Reprodutor musical  
- `IPhone` → AparelhoTelefonico  
- `IPhone` → NavegadorInternet

# 🚀 Como Executar

### 1. Usando terminal do VsCode

src -> estabelecimento -> fabrica.java

### 2. Execute - Clicar em RUN

# ▶️ Exemplo de Saída

```
Testando IPhodApp!
IPodApp tocar
IPodApp pausar
IPodApp selecionar música: Djavan - Asa
************************
Testando PhoneApp!
PhoneApp ligar: 123456789
PhoneApp atender
PhoneApp iniciarCorreioVoz
************************
Testando navegador na internet!
InternetApp exibirPagina: https://www.google.com
InternetApp adicionarNovaAba
InternetApp atualizarPagina
************************
Testando IPhone: Reprodutor Musical, Aparelho Telefônico e Navegador na Internet!
IPhone tocar...
IPhone pausar...
IPhone selecionar música: Djavan - Azul
IPhone ligar: 987654321
IPhone atender
IPhone iniciarCorreioVoz
IPhone exibirPagina: https://www.youtube.com
IPhone adicionarNovaAba
IPhone atualizarPagina
```

# 📚 Referência

Este projeto foi inspirado no lançamento do iPhone em 2007 e seu conceito inovador de integração de funcionalidades em um único dispositivo.

---

# 👨‍💻 Autor

Projeto desenvolvido para fins educacionais com foco em modelagem orientada a objetos.

```