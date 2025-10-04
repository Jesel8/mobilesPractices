fun main() {
    println("Introduce el valor de a (coeficiente de x^2):")
    val a = readln().toFloat()

    println("Introduce el valor de b (coeficiente de x):")
    val b = readln().toFloat()

    println("Introduce el valor de c (término independiente):")
    val c = readln().toFloat()

    val roots = Roots(a, b, c)

    roots.calculate()
}
