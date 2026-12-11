DividirConta — Bill & Tip Splitter Android App
==============================================

Summary
-------

This repository contains **DividirConta**, a lightweight native Android application built with **Kotlin** and **Jetpack Compose (Material 3)**. Its goal is to split a shared bill among a group of people while factoring in a configurable tip percentage, keeping calculation logic decoupled from the declarative UI.

Introduction
------------

**DividirConta** provides a single-screen calculator designed for quick group dining and shared expense splitting with zero setup or network dependencies.

1. **Bill amount (`Valor da Conta`)**: The user enters the total bill amount in euros (`€`), filtered to accept digits and decimal points.
2. **Tip percentage (`Gorjeta`) & Group size (`Pessoas`)**: Side-by-side numeric inputs default to `10%` tip and `2` people, with `Pessoas` restricted to integer digits.
3. **Calculation (`Calcular`)**: The action button remains disabled until a non-blank bill amount and a positive integer number of people are provided. Tapping it computes the per-person total using the formula:

```text
totalPerPerson = bill * (1 + tip / 100) / people
```

4. **Result display**: Once calculated, a translucent result card appears below the button displaying the formatted per-person share in euros (`%.2f €`).

Android Architecture
--------------------

Because DividirConta is a focused single-screen utility with no persistence or networking requirements, it uses a minimal **UI + Domain Brain** separation inside `com.upca.dividirconta` rather than introducing unnecessary ViewModel or Repository boilerplate.

From the bottom up, we now describe the implementation of each of the represented components:

### Domain Logic (`DividirContaBrain`)

`DividirContaBrain` encapsulates the pure arithmetic calculation and guards against invalid group sizes (`pessoas <= 0`):

```kotlin
package com.upca.dividirconta

class DividirContaBrain {
    fun totalPorPessoa(conta: Double, gorjeta: Double, pessoas: Int): Double {
        if (pessoas <= 0) return 0.0
        return conta * (1 + gorjeta / 100) / pessoas
    }
}
```

### UI — Jetpack Compose (`DividirContaView`)

`DividirContaView` renders a dark vertical gradient background (`#2C3E50` to `#000000`) with a centered glassmorphism-style card (`RoundedCornerShape(32.dp)` with translucent white linear gradients and border). Local screen state (`contaTexto`, `gorjetaTexto`, `pessoasTexto`, `total`, `calculado`) and the `DividirContaBrain` instance are held with `remember` / `mutableStateOf`:

```kotlin
@Composable
fun DividirContaView(modifier: Modifier = Modifier) {
    var contaTexto by remember { mutableStateOf("") }
    var gorjetaTexto by remember { mutableStateOf("10") }
    var pessoasTexto by remember { mutableStateOf("2") }
    var total by remember { mutableStateOf(0.0) }
    var calculado by remember { mutableStateOf(false) }
    val brain = remember { DividirContaBrain() }
    [...]
    Button(
        onClick = {
            total = brain.totalPorPessoa(
                contaTexto.toDoubleOrNull() ?: 0.0,
                gorjetaTexto.toDoubleOrNull() ?: 0.0,
                pessoasTexto.toIntOrNull() ?: 0
            )
            calculado = true
        },
        [...]
        enabled = contaTexto.isNotBlank() && pessoasTexto.isNotBlank() && (pessoasTexto.toIntOrNull() ?: 0) > 0
    ) {
        Text("Calcular", fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
    [...]
}
```

### Entry Point (`MainActivity`)

`MainActivity` extends `ComponentActivity` and mounts `DividirContaView()` inside `DividirContaTheme(darkTheme = false, dynamicColor = false)` and a full-size Material 3 `Surface`.

Discussion
----------

DividirConta intentionally favors simplicity: isolating the formula in `DividirContaBrain` makes the business rule trivially unit-testable on the JVM without Android dependencies, while Jetpack Compose handles layout, input filtering, and conditional result rendering in a single self-contained file.

Several practical trade-offs are worth noting if the app were to evolve beyond an introductory utility:

- **Configuration change persistence**: Using `remember` instead of `rememberSaveable` (or a `ViewModel`) means entered values and the calculated result reset on screen rotation. Switching the input states to `rememberSaveable` would preserve user input across configuration changes with minimal overhead.
- **Decimal input validation & currency precision**: Filtering with `c.isDigit() || c == '.'` allows multiple decimal points (e.g., `"12..5"`), which causes `toDoubleOrNull()` to fall back to `0.0`. Using `BigDecimal` for monetary math and validating at most one decimal separator (or locale-aware comma/dot handling) would make financial rounding exact.
- **Live calculation vs. explicit trigger**: Computing the split only when the user taps `Calcular` keeps the UI calm, though deriving `total` reactively from the input fields (or clearing `calculado` on edit) would prevent stale results from remaining visible after an input is modified.

License & copyright
-------------------

Copyright 2026 Tiago Fontes

Licensed under [MIT License](LICENSE)
