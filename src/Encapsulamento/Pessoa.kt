package Encapsulamento

class Pessoa {
    var nome = "Desconhecido"
//        set(value : String){
//            if(value.isEmpty())
//                field = value
//            else
//                println("Nome Inválido!")
//        }
            set (value: String) = Unit
            get(){return field.uppercase()}

    
    var idade = 0
}