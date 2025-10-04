class Practica {
    fun main (args: Array<String>) {
        println("===Ingresa los datos===")
        var number: Int = readln().toInt()

        for (i in 1..number) {
            var result = i * i
            println("$i^2 = $result")
        }
    }
}