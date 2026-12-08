package com.upca.dividirconta

class DividirContaBrain {
    fun totalPorPessoa(conta: Double, gorjeta: Double, pessoas: Int): Double {
        if (pessoas <= 0) return 0.0
        return conta * (1 + gorjeta / 100) / pessoas
    }
}
