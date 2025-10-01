
    class Funcionarios (
    var nomeFun: String,
    var cargo: String,
    var salario: Double = 1500.0,
    var horaEx: Int,
    var gratificacao: Int
    ){
        fun salarioTotal(){
            salario += salario * 0.05 * horaEx * gratificacao

            var a = 2
        }
    }
    fun main() {
}