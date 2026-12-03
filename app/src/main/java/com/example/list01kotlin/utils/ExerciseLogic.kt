package com.example.list01kotlin.utils

object ExerciseLogic {
    fun checkParImpar(n: Int): String {
        val resto = n % 2
        return if (resto == 0) {
            "O número $n é PAR (resto da divisão por 2 = 0)"
        } else {
            "O número $n é ÍMPAR (resto da divisão por 2 = 1)"
        }
    }

    fun checkPositivoNegativo(n: Double): String {
        return when {
            n > 0 -> "O número $n é POSITIVO"
            n < 0 -> "O número $n é NEGATIVO"
            else -> "O número é ZERO"
        }
    }

    fun classifyAge(age: Int): String {
        return when {
            age < 0 -> "Idade inválida"
            age < 12 -> "Criança"
            age in 12..17 -> "Adolescente"
            age in 18..59 -> "Adulto"
            else -> "Idoso"
        }
    }

    fun multiplicationTable(n: Int): List<String> {
        return (1..10).map { i -> "$n × $i = ${n * i}" }
    }

    fun parseCommaSeparatedDoubles(input: String): List<Double> {
        return input.split(",")
            .mapNotNull { it.trim().toDoubleOrNull() }
    }

    fun parseCommaSeparatedInts(input: String): List<Int> {
        return input.split(",")
            .mapNotNull { it.trim().toIntOrNull() }
    }

    fun sumArray(input: String): Pair<Double, String> {
        val list = parseCommaSeparatedDoubles(input)
        val sum = list.sum()
        return Pair(sum, "Array: [${list.joinToString(", ")}] → Soma = $sum")
    }

    fun maxInArray(input: String): Pair<Double?, String> {
        val list = parseCommaSeparatedDoubles(input)
        val max = list.maxOrNull()
        return Pair(max, if (max != null) "Array: [${list.joinToString(", ")}] → Maior número = $max" else "Nenhum número válido inserido")
    }

    fun countdown(n: Int): List<Int> {
        val start = if (n < 0) 0 else n
        return (start downTo 0).toList()
    }

    fun sumEvenArray(input: String): Pair<Int, String> {
        val list = parseCommaSeparatedInts(input)
        val evens = list.filter { it % 2 == 0 }
        val sum = evens.sum()
        return Pair(sum, "Array: [${list.joinToString(", ")}] \nNúmeros pares: [${evens.joinToString(", ")}] \nSoma dos pares = $sum")
    }

    fun doubleValue(n: Double): Double {
        return n * 2.0
    }

    fun calculateAverage(n1: Double, n2: Double, n3: Double): Double {
        return (n1 + n2 + n3) / 3.0
    }

    fun celsiusToFahrenheit(c: Double): Double {
        return c * 1.8 + 32.0
    }
}
