import kotlin.text.toInt

fun main() {
    val a = readln()
    val a1 = a.toInt()
    val b = readln()
    val b1 = b.toInt()
    val c = readln()
    val c1 = c.toInt()
    val d = readln()
    val d1 = d.toInt()
    val e = readln()
    val e1 = e.toInt()
    val numeros = listOf(a1, b1, c1, d1, e1)
    var suma = 0
    for (num in numeros) {
        suma += num
    }
    val promedio = suma.toDouble() / numeros.size
    println("La lista de números es: $numeros")
    println("El promedio es: $promedio")
}