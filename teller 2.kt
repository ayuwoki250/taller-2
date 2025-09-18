fun main() {
    val i = 1
    val factorial: (Int) -> Int = { a ->
        var result = 1
        for (i in 1..a) {
            result *= i
        }
        result
    }
    val b = readln()
    val a = b.toInt()
    val resultado = if (a != 0) factorial(a) else 1
    println("resultado = $resultado")
}