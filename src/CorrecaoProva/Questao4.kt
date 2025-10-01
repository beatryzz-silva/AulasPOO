package CorrecaoProva

class Conquista (private var nome: String, private var ponto: Int) {
    companion object {
        var pontuacaoTotal = 0
    }

    fun desbloquearConquista(){
        ConquistaManager.ConquistaDesbloqueadas.add(this.nome)
        pontuacaoTotal += this.ponto
        println("Conquista ${this.nome} desbloquear - Pontos ${this.ponto}")
    }
}

object ConquistaManager {
    var ConquistaDesbloqueadas:MutableList<String> = mutableListOf<String>()

    fun listarConquistasDesbloqueadas(){
        ConquistaDesbloqueadas.forEach{
            println(it)
        }
    }
}

fun main(){
    println("Questão 4")
    var c1 = Conquista("Alma de Aço", 100)
    var c2 = Conquista("Final do bem", 50)
    var c3 = Conquista("Nome do jogo", 80)

    c1.desbloquearConquista()
    c2.desbloquearConquista()

    ConquistaManager.listarConquistasDesbloqueadas()
}