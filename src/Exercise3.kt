fun main() {
    println("=== Verificación de inicio de recorrido Uber ===")
    println("Instrucciones:")
    println("- Ingresa la distancia del conductor en km (ej. 0.3)")
    println("- Ingresa la disponibilidad: true = disponible, false = no disponible")

    print("Distancia (km): ")
    val distance = readln().toDouble()

    print("Disponibilidad (true/false): ")
    val isAvailable = readln().toBoolean()

    if (distance <= 0.5 && isAvailable) {
        println("Listo para iniciar recorrido")
    } else if (distance <= 0.5 && !isAvailable) {
        println("Conductor cercano, pero no disponible")
    } else if (distance > 0.5 && isAvailable) {
        println("Conductor disponible pero muy lejos, aplicarán tarifas más altas")
    } else {
        println("No hay conductores disponibles")
    }
}