fun main(args: Array<String>) {
    println("===Ingresa los datos===")
    val number: Int = readln().toInt()

    var sumFor = 0
    for (i in 1..number) {
        sumFor += i
    }
    println("La suma es: $sumFor" )
    var aux = 1
    var factorialNum = 1
    while (aux <= number){
        factorialNum *= aux
        aux ++
    }
    println("El factorial es: $factorialNum")
}
