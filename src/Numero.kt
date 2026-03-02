fun main() {
    print("Digite dois números: ")
    val number1 = readln().toDouble()
    val number2 = readln().toDouble()

    println("Você escolheu esses dois números: $number1 e $number2")
    println("Agora escolha:")
    println("1 - Multiplicar")
    println("2 - Subtrair")
    println("3 - Dividir")
    println("4 - Adicionar")

    val escolha = readln().toInt()

    if (escolha == 1) {
        println("Resultado: ${number1 * number2}")
    } else if (escolha == 2) {
        println("Resultado: ${number1 - number2}")
    } else if (escolha == 3) {
        println("Resultado: ${number1 / number2}")
    } else if (escolha == 4) {
        println("Resultado: ${number1 + number2}")
    } else {
        println("Opção inválida")
    }
}
