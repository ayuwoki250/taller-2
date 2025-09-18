fun main() {
    val n = 10 // Número de términos de la serie
    var a = 0
    var b = 1
    println("La serie de Fibonacci es:")
    for (i in 1..n) {
        print("$a ")
        val temp = a
        a = b
        b = temp + b
    }
}