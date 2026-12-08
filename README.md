# DividirConta

![Android](https://img.shields.io/badge/Android-API%2024%2B-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF?logo=kotlin&logoColor=white)
![Licença](https://img.shields.io/badge/Licen%C3%A7a-MIT-blue)

Aplicação Android simples e direta para dividir o valor de uma conta entre várias pessoas, incluindo percentagem de gorjeta. Elimina contas manuais em refeições ou despesas de grupo, calculando automaticamente o montante exato a pagar por cada pessoa.

## Índice

- [Pré-requisitos e instalação](#pré-requisitos-e-instalação)
- [Como usar](#como-usar)
- [Contribuição e licença](#contribuição-e-licença)

## Pré-requisitos e instalação

### Dependências necessárias

- **Android Studio** (versão recente com suporte a Jetpack Compose)
- **JDK 17+** (incluído no Android Studio)
- **Android SDK** com API 24+ (emulador ou dispositivo físico)

### Instalação e compilação

```bash
git clone https://github.com/Fontes9/DividirConta.git
cd DividirConta
```

No Windows (PowerShell/CMD):

```powershell
.\gradlew.bat :app:assembleDebug
```

No macOS/Linux:

```bash
./gradlew :app:assembleDebug
```

Em alternativa, abra a pasta `DividirConta` no **Android Studio**, aguarde pelo **Gradle Sync** e clique em **Run**.

## Como usar

1. Introduza o **valor total da conta**.
2. Defina a **percentagem de gorjeta** pretendida (ex.: `0%`, `10%`, `15%`).
3. Indique o **número de pessoas** para dividir a despesa.
4. Consulte imediatamente o **total por pessoa**, calculado segundo a fórmula `conta × (1 + gorjeta / 100) / pessoas`.

### Exemplo prático

- Conta: `80,00 €`
- Gorjeta: `10%`
- Pessoas: `4`
- **Resultado por pessoa**: `22,00 €`

### Estrutura principal

```text
app/src/main/java/com/upca/dividirconta/
├── MainActivity.kt        # Ponto de entrada da aplicação
├── DividirContaView.kt    # Interface em Jetpack Compose
└── DividirContaBrain.kt   # Lógica de cálculo do total por pessoa
```

## Contribuição e licença

### Contribuição

1. Abra uma *issue* para reportar bugs ou propor melhorias.
2. Faça *fork* do repositório e crie uma *branch* para a sua alteração (`git checkout -b feature/melhoria`).
3. Submeta um *Pull Request* com uma breve explicação da alteração.

### Licença

Este projeto está disponível sob a licença **MIT**.
