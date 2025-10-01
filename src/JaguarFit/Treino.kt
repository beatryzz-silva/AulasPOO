package JaguarFit

class Treino(
    var descricao: String,
    var qtdMinutos: Int)
{
    fun mostrarTreino(){
        println("- Treino: ${descricao} (${qtdMinutos}")
    }


}