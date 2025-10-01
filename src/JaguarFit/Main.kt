package JaguarFit

fun main(){

    println("-- Bem vindo ao JaguarFit --")

    var plano1 = Plano("Basico", 50.00, 3)
    var plano2 = Plano("Vip", 75.00, 5)
    var plano3 = Plano("premium", 95.00, 7)

    plano1.mostrarPlano()
    plano2.mostrarPlano()
    plano3.mostrarPlano()

    var marcelo = Aluno(1, "Marcelo da silva", plano1)
    var alcindo = Aluno(2, "Alcindo da silva", plano2)
    var elias   = Aluno(2, "Elias da silva", plano3)


    marcelo.mostrarDados()
    alcindo.mostrarDados()
    elias.mostrarDados()

    var treino1 = Treino("Crucifixo no banco com halteres", 2)
    treino1.mostrarTreino()

    var genivaldo = Instrutor(111, "Genivaldo Neto")
    var treinoPernas: Treino = genivaldo.criarTreino("Leg Press", 5 )
    var treinoCostas: Treino = genivaldo.criarTreino("Remada baixa", 6 )
    var treinoPeito: Treino = genivaldo.criarTreino("Cross Over", 5 )

    genivaldo.adicionarTreinoParaAluno(treinoPernas, marcelo)
    genivaldo.adicionarTreinoParaAluno(treinoPeito, marcelo)
    genivaldo.adicionarTreinoParaAluno(treinoPeito, alcindo)
    genivaldo.adicionarTreinoParaAluno(treinoCostas, elias)


    marcelo.mostrarTreinos()
    alcindo.mostrarTreinos()
    elias.mostrarTreinos()



}