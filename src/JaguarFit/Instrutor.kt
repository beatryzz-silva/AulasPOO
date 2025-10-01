package JaguarFit

class Instrutor(
    private var id: Int,
    private var nome: String )
{
    fun criarTreino(descricao: String, qtdMinutos: Int): Treino{
        println("Treino criado pelo instrutor ${nome}")
        return Treino(descricao, qtdMinutos)
    }

    fun adicionarTreinoParaAluno(treinos: Treino, aluno: Aluno){
      aluno.adicionarTreino(treinos)

    }
}