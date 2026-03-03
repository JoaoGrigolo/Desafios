package Desafio.VeryEasy

fun main(){

    println("Calculadora Inteligente")
    println("dosi numeros de 0 a 9")

    var calculo = readln().replace(" "," ")

    if (calculo.contains("+")) {
        val resultado = calculo.split('+')
        println(resultado[0].toInt() + resultado[1].toInt())

    } else if (calculo.contains("-")) {
        val resultado = calculo.split('-')
        println(resultado[0].toInt() - resultado[1].toInt())

    } else if (calculo.contains("*")) {
        val resultado = calculo.split('*')
        println(resultado[0].toInt() * resultado[1].toInt())

    } else if (calculo.contains("/")) {
        val resultado = calculo.split('/')
        println(resultado[0].toInt() / resultado[1].toInt())
    }


    print("Resultado: $calculo")


}
