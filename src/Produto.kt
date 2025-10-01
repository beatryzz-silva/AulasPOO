// QUESTÃO 3

class Produto(
    var nomeP: String,
    var tipoP: String,
    var valorP: Double

)
fun main(){
    var produto1 = Produto("PS5", "Video Game", 3.500)
    var produto2 = Produto("JBL", "Eletronico", 1.000)
    println("Produto 1: ")
    println(produto1.nomeP)
    println(produto1.tipoP)
    println(produto1.valorP)

    println("Produto 2: ")
    println(produto2.nomeP)
    println(produto2.tipoP)
    println(produto2.valorP)
}