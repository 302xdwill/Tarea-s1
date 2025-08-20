package com.example.tarea_s1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.tarea_s1.ui.theme.Tareas1Theme
import kotlin.math.sqrt

// ---------------- Constantes globales ----------------
const val APP_NAME = "Clase1App"
const val APP_VERSION = "1.0.0"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Tareas1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }

        // 🔹 Activa las tareas una por una
        tareaA1()
        // tareaA2()
        // tareaA3()
        // tareaA4()
        // tareaA5()
        // tareaA6()
        // tareaA7()
        // tareaA8()
        // tareaA9()
        // tareaA10()
        // tareaA11()
    }
}

// ---------------- A1 Variables y constantes ----------------
fun tareaA1() {
    var contador: Int = 0
    var mensaje: String = "Hola"
    val PI: Double = 3.14159
    val DIAS_SEMANA: Int = 7

    println("A1: Nombre app: $APP_NAME")
    println("A1: Versión: $APP_VERSION")
    println("A1: $mensaje, contador=$contador")
    println("A1: PI=$PI, días=$DIAS_SEMANA")
}

// ---------------- A2 Tipos numéricos ----------------
fun tareaA2() {
    val numeroInt: Int = 42
    val numeroLong: Long = 123456789L
    val numeroFloat: Float = 3.14f
    val numeroDouble: Double = 2.71828

    println("A2: Int=$numeroInt, Long=$numeroLong, Float=$numeroFloat, Double=$numeroDouble")
}

// ---------------- A3 if como expresión ----------------
fun calificar(nota: Int): String = if (nota >= 11) "Aprobado" else "Desaprobado"

fun tareaA3() {
    val notas = listOf(5, 10, 11, 15, 20)
    notas.forEach { println("A3: Nota=$it => ${calificar(it)}") }
}

// ---------------- A4 when con rangos ----------------
fun clasificarEdad(edad: Int): String = when (edad) {
    in 0..12 -> "Niño"
    in 13..17 -> "Adolescente"
    in 18..59 -> "Adulto"
    else -> "Mayor"
}

fun tareaA4() {
    val edades = listOf(5, 16, 25, 60)
    edades.forEach { println("A4: Edad=$it => ${clasificarEdad(it)}") }
}

// ---------------- A5 Bucles while y for ----------------
fun tareaA5() {
    val numero = 5

    println("A5: Tabla con while")
    var i = 1
    while (i <= 10) {
        println("$numero x $i = ${numero * i}")
        i++
    }

    println("A5: Tabla con for")
    for (j in 1..10) {
        println("$numero x $j = ${numero * j}")
    }
}

// ---------------- A6 Colecciones ----------------
data class Producto(val id: Int, val nombre: String, val precio: Double, val stock: Int)

fun tareaA6() {
    val productos = listOf(
        Producto(1, "Laptop", 2500.0, 5),
        Producto(2, "Mouse", 50.0, 0),
        Producto(3, "Teclado", 120.0, 3),
        Producto(4, "Monitor", 800.0, 0),
        Producto(5, "Impresora", 600.0, 2)
    )

    val nombres = productos.filter { it.stock > 0 }.map { it.nombre }
    val total = productos.sumOf { it.precio }
    val sinStock = productos.count { it.stock == 0 }

    println("A6: Nombres con stock: $nombres")
    println("A6: Total precios: $total")
    println("A6: Productos sin stock: $sinStock")
}

// ---------------- A7 Null safety ----------------
fun aEnteroSeguro(s: String): Int? = s.toIntOrNull()

fun tareaA7() {
    val valores = listOf("123", "abc", "45")
    for (v in valores) {
        val numero = aEnteroSeguro(v) ?: -1
        println("A7: Valor=$v => $numero")
    }
}

// ---------------- A8 Funciones puras ----------------
fun esPrimo(n: Int): Boolean {
    if (n < 2) return false
    for (i in 2..sqrt(n.toDouble()).toInt()) {
        if (n % i == 0) return false
    }
    return true
}

fun fibonacci(n: Int): List<Int> {
    if (n <= 0) return emptyList()
    if (n == 1) return listOf(0)
    val lista = mutableListOf(0, 1)
    while (lista.size < n) {
        val size = lista.size
        lista.add(lista[size - 1] + lista[size - 2])
    }
    return lista
}

fun tareaA8() {
    val fib = fibonacci(10)
    println("A8: Fibonacci(10) = $fib")
    listOf(2, 4, 17).forEach { println("¿$it es primo? ${esPrimo(it)}") }
}

// ---------------- A9 Clases vs data class ----------------
class Persona(val nombre: String, var edad: Int) {
    fun cumplirAnios() {
        edad++
    }

    fun presentacion(): String = "Soy $nombre y tengo $edad años"
}

data class Usuario(val nombre: String, val edad: Int)

fun tareaA9() {
    val persona = Persona("Carlos", 20)
    persona.cumplirAnios()
    println("A9: ${persona.presentacion()}")

    val usuario1 = Usuario("Ana", 25)
    val usuario2 = usuario1.copy(edad = 26)
    println("A9: Usuario1=$usuario1, Usuario2=$usuario2")
    println("A9: ¿Usuario1==Usuario2? ${usuario1 == usuario2}")
}

// ---------------- A10 Extensiones ----------------
fun List<Int>.media(): Double = if (isEmpty()) 0.0 else average()
fun String.capitalizarPrimera(): String =
    this.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }

fun tareaA10() {
    val lista = listOf(1, 2, 3, 4, 5)
    println("A10: Media=${lista.media()}")
    println("A10: Capitalizar='hola mundo' => ${"hola mundo".capitalizarPrimera()}")
}

// ---------------- A11 Mini reporte ----------------
fun tareaA11() {
    val nums = (1..20).toList()
    val pares = nums.filter { it % 2 == 0 }
    val suma = pares.sum()
    val promedio = pares.average()

    println("A11: Pares=$pares")
    println("A11: Suma=$suma")
    println("A11: Promedio=$promedio")
}

// ---------------- UI de Compose ----------------
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Tareas1Theme {
        Greeting("Android")
    }
}
