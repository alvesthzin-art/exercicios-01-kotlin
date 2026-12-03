package com.example.list01kotlin.model

data class ExerciseModel(
    val id: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val originalQuestion: String
)

object ExercisesData {
    val list = listOf(
        ExerciseModel(
            id = 1,
            title = "Par ou Ímpar",
            subtitle = "Verificação de paridade",
            description = "Informe um número para verificar se ele é par (resto = 0) ou ímpar (resto = 1).",
            originalQuestion = "1 -) Crie uma variável numérica e diga se o número é par ou (resto da divisão por 2 = 0) ímpar (resto da divisão por 2 = 1)"
        ),
        ExerciseModel(
            id = 2,
            title = "Positivo, Negativo ou Zero",
            subtitle = "Sinal do número",
            description = "Verifique se o número informado é positivo, negativo ou zero.",
            originalQuestion = "2 -) Crie uma variável numérica e exiba se o número é positivo, negativo ou zero"
        ),
        ExerciseModel(
            id = 3,
            title = "Classificação Etária",
            subtitle = "Faixa etária por idade",
            description = "Informe a idade: Criança (<12), Adolescente (12-17), Adulto (18-59) ou Idoso (60+).",
            originalQuestion = "3 -) Crie uma variável idade e diga \"Criança\" caso seja menor de 12, \"Adolescente\" entre 12 e 17, \"Adulto\" entre 18 e 59 e \"Idoso\" se 60 ou mais"
        ),
        ExerciseModel(
            id = 4,
            title = "Tabuada",
            subtitle = "Tabuada de 1 a 10",
            description = "Digite um número para ver sua tabuada completa de 1 a 10.",
            originalQuestion = "4 -) Crie uma variável numérica e exiba sua tabuada de 1 a 10"
        ),
        ExerciseModel(
            id = 5,
            title = "Soma de Array",
            subtitle = "Soma de elementos",
            description = "Digite números separados por vírgula (ex: 1,2,3,4) para calcular a soma total.",
            originalQuestion = "5 -) Dado um array de números, calcule a soma de todos eles (ex: [1,2,3,4] → 10)"
        ),
        ExerciseModel(
            id = 6,
            title = "Maior Número",
            subtitle = "Maior elemento do array",
            description = "Digite números separados por vírgula (ex: 5,8,2,10,3) para encontrar o maior.",
            originalQuestion = "6 -) Encontre o maior número dentro de um array (ex: [5,8,2,10,3] → 10)"
        ),
        ExerciseModel(
            id = 7,
            title = "Contagem Regressiva",
            subtitle = "Contagem até zero",
            description = "Informe um número inicial para gerar a contagem regressiva até 0.",
            originalQuestion = "7 -) Crie uma variável numérica e exiba uma contagem regressiva até zero"
        ),
        ExerciseModel(
            id = 8,
            title = "Soma dos Pares",
            subtitle = "Soma de números pares em array",
            description = "Digite números separados por vírgula para somar apenas os pares.",
            originalQuestion = "8 -) Dado um array de números, calcule somente a soma dos números pares (ex: [1,2,3,4] → 6)"
        ),
        ExerciseModel(
            id = 9,
            title = "Dobro do Número",
            subtitle = "Função que retorna o dobro",
            description = "Informe um número para calcular o seu dobro através de uma função.",
            originalQuestion = "9 -) Crie uma função que receba um número e retorne o dobro dele"
        ),
        ExerciseModel(
            id = 10,
            title = "Média de Notas",
            subtitle = "Média aritmética de 3 notas",
            description = "Informe 3 notas (Nota 1, Nota 2, Nota 3) para calcular a média do aluno.",
            originalQuestion = "10 -) Faça uma função que receba 3 notas e retorne a média do aluno"
        ),
        ExerciseModel(
            id = 11,
            title = "Celsius para Fahrenheit",
            subtitle = "Conversão de temperatura",
            description = "Informe a temperatura em Celsius (°C) para converter em Fahrenheit (°F).",
            originalQuestion = "11 -) Faça uma função que receba uma temperatura Celsius (ponto flutuante) e retorne o valor em Fahrenheit (fórmula: F = C x 1.8 + 32)"
        )
    )
}
