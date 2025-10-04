fun main() {
    println("=== Números pares desde 1 hasta N ===")
    print("Ingresa un número positivo: ")
    val n = readln().toInt()

    if (n <= 0) {
        println("Inserta un número positivo")
    } else {
        // Usando for
        print("Números pares: ")
        for (i in 1..n) {
            if (i % 2 == 0) {
                if (i != 2) print(", ")
                print(i)
            }
        }
        println()
    }
}