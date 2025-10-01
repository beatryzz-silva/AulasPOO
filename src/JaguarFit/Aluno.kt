package JaguarFit

private class Historico(
    var level: Int = 0,
    var tempo: Int = 0)

class Aluno(
    private var Id: Int,
    private var nome: String,
    private var plano: Plano )
{
    private var historico = Historico()
    private val treinos: MutableList<Treino> = mutableListOf<Treino>()

    fun mostrarDados(){
        println("--- Dados do Aluno ---")
        println("nome: ${nome}")
        plano.mostrarPlano()
    }
    fun adicionarTreino(treino: Treino){
     treinos.add(treino)
    }
    fun mostrarTreinos(){
        if (treinos.isEmpty()){
            println("O aluno ${nome} não possui nenhum treino")
//        }else{
//            println("-- Treinos do aluno ${nome}")
//            for (treino: Treino in treino){
//                treino.mostrarTreino()
//            }
            treinos.forEach{it.mostrarTreino()}
        }
    }
}