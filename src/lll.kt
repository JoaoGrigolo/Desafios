import java.math.BigDecimal
import java.security.Principal

fun main() {

}
val vitrini : List<Map<String, BigDecimal>> = listOf(
    mapOf("Banana" to BigDecimal("3,32")),
    mapOf("Abacate" to BigDecimal("2,43")),
    mapOf("Arroz" to BigDecimal("5,50")),
    mapOf("limão" to BigDecimal("2,00"))
)

fun menu(){
    println("1 - Comprar produto")
    println("2 - Vender produto")
    println("3 - Ver caixa")
    println("4 - Ver Estoque")
    println("5 - Sair")

    var opcao = readln().toInt()
    when (opcao){

        1 -> "Comprando..."
        2 -> "Vendendo..."
        3 -> "Dinheiro Atual..."
        4 -> "Produtos no Estoque..."
        5 -> "Saindo..."
    }
}

open class Produto(
    var produto: Produto,
    var nome: String
)
class Estoque(
    var produto: Produto
)
class Compra(
    var produto: Produto
){
    fun comprar(){
        print("O que você Procura")
        produto.nome = readln()
        vitrini.forEach{}
    }
}
class Venda(

)
class Financeiro(
    caixa: BigDecimal = "100.00".toBigDecimal()
)