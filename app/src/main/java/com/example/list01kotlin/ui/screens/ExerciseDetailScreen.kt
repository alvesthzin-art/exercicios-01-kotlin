package com.example.list01kotlin.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.list01kotlin.model.ExerciseModel
import com.example.list01kotlin.utils.ExerciseLogic

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseDetailScreen(
    exercise: ExerciseModel,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Exercício ${exercise.id}: ${exercise.title}") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Enunciado Card
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Enunciado da Questão:",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = exercise.originalQuestion,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            // Interactive Content based on exercise id
            when (exercise.id) {
                1 -> Exercise1Content()
                2 -> Exercise2Content()
                3 -> Exercise3Content()
                4 -> Exercise4Content()
                5 -> Exercise5Content()
                6 -> Exercise6Content()
                7 -> Exercise7Content()
                8 -> Exercise8Content()
                9 -> Exercise9Content()
                10 -> Exercise10Content()
                11 -> Exercise11Content()
            }
        }
    }
}

@Composable
fun Exercise1Content() {
    var inputStr by remember { mutableStateOf("7") }
    var result by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = inputStr,
            onValueChange = { inputStr = it },
            label = { Text("Digite um número inteiro") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val n = inputStr.toIntOrNull()
                result = if (n != null) {
                    ExerciseLogic.checkParImpar(n)
                } else {
                    "Por favor, insira um número inteiro válido."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Verificar Par ou Ímpar")
        }

        if (result.isNotEmpty()) {
            ResultCard(result)
        }
    }
}

@Composable
fun Exercise2Content() {
    var inputStr by remember { mutableStateOf("-5") }
    var result by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = inputStr,
            onValueChange = { inputStr = it },
            label = { Text("Digite um número (positivo, negativo ou zero)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val n = inputStr.toDoubleOrNull()
                result = if (n != null) {
                    ExerciseLogic.checkPositivoNegativo(n)
                } else {
                    "Por favor, insira um número válido."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Verificar Sinal")
        }

        if (result.isNotEmpty()) {
            ResultCard(result)
        }
    }
}

@Composable
fun Exercise3Content() {
    var inputStr by remember { mutableStateOf("25") }
    var result by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = inputStr,
            onValueChange = { inputStr = it },
            label = { Text("Digite a idade") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val age = inputStr.toIntOrNull()
                result = if (age != null) {
                    "Idade: $age → ${ExerciseLogic.classifyAge(age)}"
                } else {
                    "Por favor, insira uma idade válida."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Classificar Idade")
        }

        if (result.isNotEmpty()) {
            ResultCard(result)
        }
    }
}

@Composable
fun Exercise4Content() {
    var inputStr by remember { mutableStateOf("5") }
    var tableLines by remember { mutableStateOf(listOf<String>()) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = inputStr,
            onValueChange = { inputStr = it },
            label = { Text("Digite um número para a tabuada") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val n = inputStr.toIntOrNull()
                tableLines = if (n != null) {
                    ExerciseLogic.multiplicationTable(n)
                } else {
                    listOf("Por favor, insira um número válido.")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Gerar Tabuada")
        }

        if (tableLines.isNotEmpty()) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Tabuada:", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer)
                    tableLines.forEach { line ->
                        Text(text = line, color = MaterialTheme.colorScheme.onSecondaryContainer)
                    }
                }
            }
        }
    }
}

@Composable
fun Exercise5Content() {
    var inputStr by remember { mutableStateOf("1, 2, 3, 4, 10") }
    var resultText by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = inputStr,
            onValueChange = { inputStr = it },
            label = { Text("Números separados por vírgula") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val (_, details) = ExerciseLogic.sumArray(inputStr)
                resultText = details
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular Soma do Array")
        }

        if (resultText.isNotEmpty()) {
            ResultCard(resultText)
        }
    }
}

@Composable
fun Exercise6Content() {
    var inputStr by remember { mutableStateOf("5, 8, 2, 10, 3") }
    var resultText by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = inputStr,
            onValueChange = { inputStr = it },
            label = { Text("Números separados por vírgula") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val (_, details) = ExerciseLogic.maxInArray(inputStr)
                resultText = details
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Encontrar Maior Número")
        }

        if (resultText.isNotEmpty()) {
            ResultCard(resultText)
        }
    }
}

@Composable
fun Exercise7Content() {
    var inputStr by remember { mutableStateOf("10") }
    var countdownList by remember { mutableStateOf(listOf<Int>()) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = inputStr,
            onValueChange = { inputStr = it },
            label = { Text("Número inicial da contagem") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val n = inputStr.toIntOrNull()
                countdownList = if (n != null) {
                    ExerciseLogic.countdown(n)
                } else {
                    emptyList()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Iniciar Contagem Regressiva")
        }

        if (countdownList.isNotEmpty()) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Contagem: ${countdownList.joinToString(" → ")}", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun Exercise8Content() {
    var inputStr by remember { mutableStateOf("1, 2, 3, 4, 5, 6") }
    var resultText by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = inputStr,
            onValueChange = { inputStr = it },
            label = { Text("Números separados por vírgula") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val (_, details) = ExerciseLogic.sumEvenArray(inputStr)
                resultText = details
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Somar Apenas Números Pares")
        }

        if (resultText.isNotEmpty()) {
            ResultCard(resultText)
        }
    }
}

@Composable
fun Exercise9Content() {
    var inputStr by remember { mutableStateOf("15") }
    var resultText by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = inputStr,
            onValueChange = { inputStr = it },
            label = { Text("Digite um número") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val n = inputStr.toDoubleOrNull()
                resultText = if (n != null) {
                    val doubleVal = ExerciseLogic.doubleValue(n)
                    "O dobro de $n é $doubleVal"
                } else {
                    "Por favor, insira um número válido."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular Dobro")
        }

        if (resultText.isNotEmpty()) {
            ResultCard(resultText)
        }
    }
}

@Composable
fun Exercise10Content() {
    var nota1 by remember { mutableStateOf("7.5") }
    var nota2 by remember { mutableStateOf("8.0") }
    var nota3 by remember { mutableStateOf("9.0") }
    var resultText by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = nota1,
            onValueChange = { nota1 = it },
            label = { Text("Nota 1") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = nota2,
            onValueChange = { nota2 = it },
            label = { Text("Nota 2") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = nota3,
            onValueChange = { nota3 = it },
            label = { Text("Nota 3") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val n1 = nota1.toDoubleOrNull()
                val n2 = nota2.toDoubleOrNull()
                val n3 = nota3.toDoubleOrNull()
                resultText = if (n1 != null && n2 != null && n3 != null) {
                    val avg = ExerciseLogic.calculateAverage(n1, n2, n3)
                    val status = if (avg >= 6.0) "Aprovado(a)" else "Reprovado(a)"
                    "Notas: [$n1, $n2, $n3]\nMédia = %.2f → Status: %s".format(avg, status)
                } else {
                    "Por favor, insira três notas válidas."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular Média")
        }

        if (resultText.isNotEmpty()) {
            ResultCard(resultText)
        }
    }
}

@Composable
fun Exercise11Content() {
    var celsiusStr by remember { mutableStateOf("25.0") }
    var resultText by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = celsiusStr,
            onValueChange = { celsiusStr = it },
            label = { Text("Temperatura em Celsius (°C)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val c = celsiusStr.toDoubleOrNull()
                resultText = if (c != null) {
                    val f = ExerciseLogic.celsiusToFahrenheit(c)
                    "%.1f °C equivale a %.1f °F\n(F = C × 1.8 + 32)".format(c, f)
                } else {
                    "Por favor, insira uma temperatura válida."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Converter para Fahrenheit")
        }

        if (resultText.isNotEmpty()) {
            ResultCard(resultText)
        }
    }
}

@Composable
fun ResultCard(text: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "✨ Resultado:",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
